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

import io.uverify.backend.extension.config.AymVisionProperties;
import io.uverify.backend.extension.dto.aymvision.CompletionCertificate;
import io.uverify.backend.extension.entity.AymCompletionCertEntity;
import io.uverify.backend.extension.entity.AymUserCourseStateEntity;
import io.uverify.backend.extension.entity.AymUserProfileEntity;
import io.uverify.backend.extension.entity.AymUserProfileId;
import io.uverify.backend.extension.repository.AymCompletionCertRepository;
import io.uverify.backend.extension.repository.AymUserCourseStateRepository;
import io.uverify.backend.extension.repository.AymUserProfileRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/** Data minimisation and retention for the AYM extension. */
@ExtendWith(MockitoExtension.class)
class AymPrivacyTest {

    private static final String PK = "ab".repeat(32);
    private static final String PROFILE = "profile-x";

    @Mock AymUserCourseStateRepository courseStateRepo;
    @Mock AymCompletionCertRepository certRepo;
    @Mock AymCertificateIssuer issuer;
    @Mock AymUserProfileRepository profileRepo;

    @Test
    @SuppressWarnings("unchecked")
    void certificate_containsNoIdentifiers_inUrlOrMetadata() {
        AymVisionProperties props = new AymVisionProperties();
        props.setUiBaseUrl("https://app.example");
        AymCompletionCertificateService service =
                new AymCompletionCertificateService(courseStateRepo, certRepo, issuer, props);
        when(certRepo.findById(any())).thenReturn(Optional.empty());
        when(courseStateRepo.findByPublicKeyAndProfileId(PK, PROFILE)).thenReturn(
                List.of("s1e01", "s1e02", "s1e03", "s1e04", "s1e05").stream()
                        .map(c -> new AymUserCourseStateEntity(PK, PROFILE, c, "FINISHED")).toList());

        CompletionCertificate cert = service.checkAndIssue(PK, PROFILE);

        assertThat(cert.verifyUrl()).isEqualTo("https://app.example/verify/" + cert.hash());
        assertThat(cert.verifyUrl()).doesNotContain(PK).doesNotContain(PROFILE);
        ArgumentCaptor<Map<String, Object>> meta = ArgumentCaptor.forClass(Map.class);
        verify(issuer).issue(anyString(), meta.capture());
        assertThat(meta.getValue()).doesNotContainKey("profileId");
        assertThat(meta.getValue().values()).doesNotContain(PROFILE, PK);
    }

    @Test
    void stripeSessionKey_isHashNotSessionId() {
        String key = AymStripePurchaseService.sessionKey("cs_live_123");
        assertThat(key).hasSize(64).doesNotContain("cs_live");
        assertThat(AymStripePurchaseService.sessionKey("cs_live_123")).isEqualTo(key);
    }

    @Test
    void retention_deletesProfilesInactiveFor24Months_includingCertificate() {
        AymRetentionService service = new AymRetentionService(profileRepo, certRepo, 24);
        Instant now = Instant.parse("2028-12-01T00:00:00Z");
        AymUserProfileEntity old = new AymUserProfileEntity(PK, PROFILE, "salt", null);
        when(profileRepo.findByLastSeenAtBefore(now.atOffset(ZoneOffset.UTC).minusMonths(24).toInstant()))
                .thenReturn(List.of(old));
        when(certRepo.existsById(new AymUserProfileId(PK, PROFILE))).thenReturn(true);

        assertThat(service.deleteInactive(now)).isEqualTo(1);
        verify(certRepo).deleteById(new AymUserProfileId(PK, PROFILE));
        verify(profileRepo).delete(old);
    }

    @Test
    void retention_canBeSwitchedOff() {
        AymRetentionService service = new AymRetentionService(profileRepo, certRepo, 0);
        assertThat(service.deleteInactive(Instant.now())).isZero();
        verifyNoInteractions(profileRepo, certRepo);
    }
}
