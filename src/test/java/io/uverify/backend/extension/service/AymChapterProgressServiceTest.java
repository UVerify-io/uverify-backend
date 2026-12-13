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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AymChapterProgressServiceTest {

    private static final String PK = "aa".repeat(32);
    private static final String PROFILE = "profile-a";
    private static final String COURSE = "s1e01";

    @Mock AymUserProfileRepository profileRepo;
    @Mock AymChapterProgressRepository progressRepo;

    private AymChapterProgressService service;

    @BeforeEach
    void setUp() {
        service = new AymChapterProgressService(profileRepo, progressRepo);
    }

    @Test
    void record_storesNothing_whenProfileUnknown() {
        when(profileRepo.existsById(new AymUserProfileId(PK, PROFILE))).thenReturn(false);

        assertThat(service.record(PK, PROFILE, COURSE, 2)).isFalse();
        verify(progressRepo, never()).save(any());
    }

    @Test
    void record_createsBookmark_whenNoneExists() {
        when(profileRepo.existsById(new AymUserProfileId(PK, PROFILE))).thenReturn(true);
        when(progressRepo.findByPublicKeyAndProfileIdAndCourseId(PK, PROFILE, COURSE)).thenReturn(Optional.empty());

        assertThat(service.record(PK, PROFILE, COURSE, 2)).isTrue();

        ArgumentCaptor<AymChapterProgressEntity> saved = ArgumentCaptor.forClass(AymChapterProgressEntity.class);
        verify(progressRepo).save(saved.capture());
        assertThat(saved.getValue().getChapterIndex()).isEqualTo(2);
    }

    @Test
    void record_onlyMovesForward() {
        AymChapterProgressEntity existing = new AymChapterProgressEntity(PK, PROFILE, COURSE, 4);
        when(profileRepo.existsById(new AymUserProfileId(PK, PROFILE))).thenReturn(true);
        when(progressRepo.findByPublicKeyAndProfileIdAndCourseId(PK, PROFILE, COURSE)).thenReturn(Optional.of(existing));

        service.record(PK, PROFILE, COURSE, 2);
        verify(progressRepo, never()).save(any());
        assertThat(existing.getChapterIndex()).isEqualTo(4);

        service.record(PK, PROFILE, COURSE, 5);
        verify(progressRepo).save(existing);
        assertThat(existing.getChapterIndex()).isEqualTo(5);
    }

    @Test
    void record_rejectsInvalidInput() {
        assertThat(service.record(PK, PROFILE, " ", 1)).isFalse();
        assertThat(service.record(PK, PROFILE, COURSE, -1)).isFalse();
        verifyNoInteractions(progressRepo);
    }
}
