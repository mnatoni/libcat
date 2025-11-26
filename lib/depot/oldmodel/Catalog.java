/*
    This file is part of libcat
    Copyright (C) MMXXV Lowbrow Software Development

    libcat is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    libcat is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with libcat.  If not, see <http://www.gnu.org/licenses/>.
*/
package org.lsd.libcat.oldmodel;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

/**
 * A catalog is a list of items.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Entity
@Table(name = "catalogs")
@NoArgsConstructor
@Getter
@Setter
public class Catalog {

    /**
     * The catalog identifier.
     */
    @Id
    @Column(nullable = false)
    private String id;

    @PrePersist
    public void prePersist() {
        if (id == null)
            id = OIDCreator.create();
    } // prePersist()

    /**
     * The tenant who owns the catalog.
     */
    @ManyToOne
    @JoinColumn(name="username", nullable=false)
    private Tenant owner;

    /**
     * How the catalog name is displayed in the application.
     */
    @Column(name = "display", nullable = false)
    private String displayName;

    /**
     * Short description of the catalog (free form).
     */
    private String description;

    /**
     * Where the catalog resides (free form).
     */
    private String location;

    /**
     * True if the catalog is active and can be used.
     */
    @Column(nullable = false)
    @ColumnDefault(value = "true")
    private Boolean active;

    /**
     * True if the catalog can be referred by other tenants besides the owner.
     */
    @Column(nullable = false)
    @ColumnDefault(value = "false")
    private Boolean shared;

} // Tenant
