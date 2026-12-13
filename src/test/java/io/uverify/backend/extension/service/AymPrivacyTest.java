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
import io.uverify.backend.extension.entity.AymUserProfileEntity;
import io.uverify.backend.extension.repository.AymUserCourseStateRepository;
import io.uverify.backend.extension.repository.AymUserProfileRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/** Data minimisation and retention for the AYM extension. */
@ExtendWith(MockitoExtension.class)
class AymPrivacyTest {

    private static final String PK = "ab".repeat(32);
    private static final String PROFILE = "profile-x";

    @Mock AymUserCourseStateRepository courseStateRepo;
    @Mock AymUserProfileRepository profileRepo;

    @Test
    void certificate_isComputedOnDemand_withoutIdentifiers() {
        AymCompletionCertificateService service = new AymCompletionCertificateService(courseStateRepo);
        List<AymUserCourseStateEntity> states = List.of("s1e01", "s1e02", "s1e03", "s1e04", "s1e05").stream()
                .map(c -> new AymUserCourseStateEntity(PK, PROFILE, c, "FINISHED")).toList();
        Instant last = Instant.parse("2026-12-01T10:00:00Z");
        for (int i = 0; i < 4; i++) {
            states.get(i).setReportedAt(Instant.parse("2026-11-0" + (i + 1) + "T10:00:00Z"));
        }
        states.get(4).setReportedAt(last);
        when(courseStateRepo.findByPublicKeyAndProfileId(PK, PROFILE)).thenReturn(states);

        CompletionCertificate first = service.checkAndIssue(PK, PROFILE);
        CompletionCertificate again = service.checkAndIssue(PK, PROFILE);

        assertThat(first.hash()).hasSize(64).isEqualTo(again.hash()); // deterministic → no storage needed
        assertThat(first.verifyUrl()).isEmpty();
        assertThat(first.hash()).doesNotContain(PK).doesNotContain(PROFILE);
        assertThat(first.completedAt()).isEqualTo(last);
    }

    @Test
    void certificate_isNull_untilAllEpisodesFinished() {
        AymCompletionCertificateService service = new AymCompletionCertificateService(courseStateRepo);
        when(courseStateRepo.findByPublicKeyAndProfileId(PK, PROFILE)).thenReturn(List.of(
                new AymUserCourseStateEntity(PK, PROFILE, "s1e01", "FINISHED")));
        assertThat(service.checkAndIssue(PK, PROFILE)).isNull();
    }

    @Test
    void stripeSessionKey_isHashNotSessionId() {
        String key = AymStripePurchaseService.sessionKey("cs_live_123");
        assertThat(key).hasSize(64).doesNotContain("cs_live");
        assertThat(AymStripePurchaseService.sessionKey("cs_live_123")).isEqualTo(key);
    }

    @Test
    void retention_deletesProfilesInactiveFor24Months() {
        AymRetentionService service = new AymRetentionService(profileRepo, 24);
        Instant now = Instant.parse("2028-12-01T00:00:00Z");
        AymUserProfileEntity old = new AymUserProfileEntity(PK, PROFILE, "salt", null);
        when(profileRepo.findByLastSeenAtBefore(now.atOffset(ZoneOffset.UTC).minusMonths(24).toInstant()))
                .thenReturn(List.of(old));

        assertThat(service.deleteInactive(now)).isEqualTo(1);
        verify(profileRepo).delete(old);
    }

    @Test
    void retention_canBeSwitchedOff() {
        AymRetentionService service = new AymRetentionService(profileRepo, 0);
        assertThat(service.deleteInactive(Instant.now())).isZero();
        verifyNoInteractions(profileRepo);
    }
}
