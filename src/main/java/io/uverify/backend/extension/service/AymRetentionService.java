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

import io.uverify.backend.extension.entity.AymUserProfileEntity;
import io.uverify.backend.extension.entity.AymUserProfileId;
import io.uverify.backend.extension.repository.AymCompletionCertRepository;
import io.uverify.backend.extension.repository.AymUserProfileRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

/**
 * Deletes all AYM data of profiles that have been inactive for a configurable
 * number of months (default 24). Deleting the profile row cascades to content,
 * course state, chapter progress and Stripe purchase records; the completion
 * certificate has no foreign key and is deleted explicitly.
 */
@Slf4j
@Service
@ConditionalOnProperty(value = "extensions.aym-vision.enabled", havingValue = "true")
public class AymRetentionService {

    private final AymUserProfileRepository profileRepo;
    private final AymCompletionCertRepository certRepo;
    private final int inactiveMonths;

    public AymRetentionService(AymUserProfileRepository profileRepo,
                               AymCompletionCertRepository certRepo,
                               @Value("${extensions.aym-vision.retention.inactive-months:24}") int inactiveMonths) {
        this.profileRepo = profileRepo;
        this.certRepo = certRepo;
        this.inactiveMonths = inactiveMonths;
    }

    @Scheduled(cron = "${extensions.aym-vision.retention.cron:0 30 3 * * *}")
    public void scheduledCleanup() {
        int deleted = deleteInactive(Instant.now());
        if (deleted > 0) {
            log.info("AYM retention: deleted {} inactive profile(s)", deleted);
        }
    }

    @Transactional
    public int deleteInactive(Instant now) {
        if (inactiveMonths <= 0) {
            return 0;
        }
        Instant cutoff = now.atOffset(ZoneOffset.UTC).minusMonths(inactiveMonths).toInstant();
        List<AymUserProfileEntity> inactive = profileRepo.findByLastSeenAtBefore(cutoff);
        for (AymUserProfileEntity p : inactive) {
            AymUserProfileId id = new AymUserProfileId(p.getPublicKey(), p.getProfileId());
            if (certRepo.existsById(id)) {
                certRepo.deleteById(id);
            }
            profileRepo.delete(p);
        }
        return inactive.size();
    }
}
