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
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.OffsetDateTime;

/**
 * A catalog is a coherent set of books, for example all the ones in a house or in a library.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Entity
@Table(name = "catalogs")
@Data
@Schema(description = "A catalog is a coherent set of books, for example all the ones in a house or in a library")
public class Catalog {

    /**
     * The name of the catalog.
     */
    @Id
    @Column(name = "name", length = 32, nullable = false)
    @Schema(description = "The name of the catalog", required = true, examples = {"Home", "Studies"}, maxLength = 32)
    @NotNull
    private String name;

    /**
     * The tenant who owns the catalog.
     */
    @Column(name = "owner", length = 256, nullable = false)
    @Schema(description = "The tenant who owns the catalog", required = true, examples = {"mnatoni"}, maxLength = 256)
    private String owner;

    /**
     * How the catalog is displayed in the application, a kind of short description.
     */
    @Column(name = "display", length = 128, nullable = false)
    @Schema(description = "How the catalog is displayed in the application, a kind of short description", required =
            true, examples = {"Early reader"}, maxLength = 128)
    @NotNull
    private String display;

    /**
     * When the catalog has been created.
     */
    @Column(name = "created", nullable = false)
    @Schema(description = "When the catalog has been created", required = true, examples = {"2025-11-22T11:40:00+01" +
            ":00"})
    private OffsetDateTime created = OffsetDateTime.now();

    /**
     * Where the catalog physically resides (the value can address the catalog in free form).
     */
    @Column(name = "location", length = 256)
    @Schema(description = "Where the catalog physically resides (the value can be empty or address the catalog in " +
            "free form)", examples = "{Living room}", maxLength = 256)
    private String location;

    /**
     * Flag that determines if the catalog can currently be used.
     */
    @Schema(description = "Flag that determines if the catalog can currently be used")
    @Column(name = "active", nullable = false)
    private Boolean active = true;

    /**
     * Flag that determines if the catalog can be referred by other tenants.
     */
    @Schema(description = "Flag that determines if the catalog can be referred by other tenants")
    @Column(name = "shared", nullable = false)
    private Boolean shared = false;

} // Catalog
