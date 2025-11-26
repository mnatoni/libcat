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

import java.util.Set;

/**
 * A tenant is a person who occupies land or property rented from a landlord.  Or an area of a database rented from a
 * system administrator.  In this area, a tenant can create almost any number of catalogs.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Entity
@Table(name = "tenants")
@NoArgsConstructor
@Getter
@Setter
public class Tenant {

    /**
     * The username of the tenant (to be used logging in)
     */
    @Id
    @Column(nullable = false)
    private String username;

    /**
     * The password of the tenant.
     */
    @Column(nullable = false)
    private String password;

    /**
     * How the tenant name is displayed in the application.
     */
    @Column(name = "display", nullable = false)
    private String displayName;

    /**
     * True if the tenant is active and can logs in.
     */
    @Column(nullable = false)
    @ColumnDefault(value = "true")
    private Boolean active;

    /**
     * An administrator is a tenant that can create other tenants (and can enable or disable them and change their
     * passwords).
     */
    @Column(nullable = false)
    @ColumnDefault(value = "false")
    private Boolean admin;

    /**
     * Catalogs belonging to the tenant.
     */
    @OneToMany(mappedBy="tenant")
    private Set<Catalog> catalogs;

} // Tenant
