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
package org.lsd.libcat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

/**
 * A catalog is a coherent list of items.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Entity
@Table(name = "Catalogs")
@Getter
@Setter
public class Catalog {

    /**
     * The name of the catalog, as well as its identifier.
     */
    @Id
    @Column(nullable = false, updatable = false, length = 32)
    private String name;

    /**
     * How the catalog name is displayed in the application.
     */
    @Column(length = 128)
    private String display;

    /**
     * The date the catalog has been created,
     */
    @Column(nullable = false)
    private OffsetDateTime cts;

    /**
     * A free form field to use to describe where the catalog resides.
     */
    @Column(length = 128)
    private String location;

    /**
     * A flag that determines if the catalog is still active.
     */
    @Column(nullable = false)
    private Boolean active;

    /**
     * A flag that determines if the catalog is browsable by other tenants besides the owner.
     */
    @Column(nullable = false)
    private Boolean shared;

    /**
     * The tenant that owns the catalog.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private Tenant owner;

    /**
     * The items in the catalog.
     */
    @OneToMany(mappedBy = "name")
    private Set<Item> nameItems = new HashSet<>();

} // Catalog
