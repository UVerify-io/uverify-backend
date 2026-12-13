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

package io.uverify.backend.extension.repository;

import io.uverify.backend.extension.entity.AymUserProfileEntity;
import io.uverify.backend.extension.entity.AymUserProfileId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AymUserProfileRepository
        extends JpaRepository<AymUserProfileEntity, AymUserProfileId> {

    /** Records activity for the inactivity-based deletion (retention). */
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(
            "update AymUserProfileEntity p set p.lastSeenAt = :now where p.publicKey = :publicKey and p.profileId = :profileId")
    int touch(@org.springframework.data.repository.query.Param("publicKey") String publicKey,
              @org.springframework.data.repository.query.Param("profileId") String profileId,
              @org.springframework.data.repository.query.Param("now") java.time.Instant now);

    java.util.List<AymUserProfileEntity> findByLastSeenAtBefore(java.time.Instant cutoff);
}
