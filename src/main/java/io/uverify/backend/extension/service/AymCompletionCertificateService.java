/*
 * UVerify Backend
 * Copyright (C) 2025 Fabian Bormann
 *
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU Affero General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU Affero General Public License for more details.
 *
 *  You should have received a copy of the GNU Affero General Public License
 *  along with this program. If not, see <http://www.gnu.org/licenses/>.
 */

package io.uverify.backend.extension.service;

import io.uverify.backend.extension.dto.aymvision.CompletionCertificate;
import io.uverify.backend.extension.entity.AymUserCourseStateEntity;
import io.uverify.backend.extension.repository.AymUserCourseStateRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * S1 completion certificate.
 *
 * Nothing is stored: the certificate is derived on request from the course-state
 * records ("episode finished"). The hash is deterministic for a profile, so the app
 * can fetch it again at any time (e.g. after moving to a new device).
 * No verify URL and no on-chain anchoring for now (would require a separate review).
 */
@Service
@ConditionalOnProperty(value = "extensions.aym-vision.enabled", havingValue = "true")
public class AymCompletionCertificateService {

    private static final List<String> S1_EPISODES = List.of("s1e01", "s1e02", "s1e03", "s1e04", "s1e05");

    private final AymUserCourseStateRepository courseStateRepo;

    public AymCompletionCertificateService(AymUserCourseStateRepository courseStateRepo) {
        this.courseStateRepo = courseStateRepo;
    }

    /**
     * Returns the S1 completion certificate if all S1 episodes are finished; null otherwise.
     * Computed on demand – no database write.
     */
    public CompletionCertificate checkAndIssue(String publicKeyHex, String profileId) {
        Map<String, Instant> finished = courseStateRepo.findByPublicKeyAndProfileId(publicKeyHex, profileId)
                .stream()
                .filter(s -> "FINISHED".equalsIgnoreCase(s.getStatus()))
                .collect(Collectors.toMap(AymUserCourseStateEntity::getCourseId,
                        AymUserCourseStateEntity::getReportedAt, (a, b) -> a));

        if (!finished.keySet().containsAll(S1_EPISODES)) {
            return null;
        }

        String hash = sha256Hex((publicKeyHex + profileId + "s1-complete").getBytes(StandardCharsets.UTF_8));
        Instant completedAt = S1_EPISODES.stream().map(finished::get).max(Comparator.naturalOrder()).orElse(null);
        return new CompletionCertificate(hash, "", completedAt);
    }

    private static String sha256Hex(byte[] data) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 not available", e);
        }
    }
}
