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

import io.uverify.backend.extension.entity.AymChapterProgressEntity;
import io.uverify.backend.extension.entity.AymUserProfileId;
import io.uverify.backend.extension.repository.AymChapterProgressRepository;
import io.uverify.backend.extension.repository.AymUserProfileRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Bookmark ("Lesezeichen"): highest completed chapter per profile and course.
 * Only stored for profiles that already exist on the server (i.e. own content).
 */
@Service
@ConditionalOnProperty(value = "extensions.aym-vision.enabled", havingValue = "true")
public class AymChapterProgressService {

    private final AymUserProfileRepository profileRepo;
    private final AymChapterProgressRepository chapterProgressRepo;

    public AymChapterProgressService(AymUserProfileRepository profileRepo,
                                     AymChapterProgressRepository chapterProgressRepo) {
        this.profileRepo = profileRepo;
        this.chapterProgressRepo = chapterProgressRepo;
    }

    /**
     * Monotonic upsert. Returns false if the profile is unknown (nothing stored).
     */
    @Transactional
    public boolean record(String publicKeyHex, String profileId, String courseId, int chapterIndex) {
        if (courseId == null || courseId.isBlank() || chapterIndex < 0) {
            return false;
        }
        if (!profileRepo.existsById(new AymUserProfileId(publicKeyHex, profileId))) {
            return false;
        }
        profileRepo.touch(publicKeyHex, profileId, Instant.now());
        chapterProgressRepo
                .findByPublicKeyAndProfileIdAndCourseId(publicKeyHex, profileId, courseId)
                .ifPresentOrElse(existing -> {
                    if (chapterIndex > existing.getChapterIndex()) {
                        existing.setChapterIndex(chapterIndex);
                        existing.setUpdatedAt(Instant.now());
                        chapterProgressRepo.save(existing);
                    }
                }, () -> chapterProgressRepo.save(
                        new AymChapterProgressEntity(publicKeyHex, profileId, courseId, chapterIndex)));
        return true;
    }

    public List<AymChapterProgressEntity> list(String publicKeyHex, String profileId) {
        return chapterProgressRepo.findByPublicKeyAndProfileId(publicKeyHex, profileId);
    }
}
