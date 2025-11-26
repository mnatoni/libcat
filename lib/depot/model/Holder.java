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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

/**
 * A holder is a person, a company, or any sort of institution (such as an author, a publisher, a performer) having to
 * do with an item.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Entity
@Table(name = "Holders")
@Getter
@Setter
public class Holder {

    /**
     * The name of the holder, as well as his/her/its/their identifier.
     */
    @Id
    @Column(nullable = false, updatable = false, length = 128)
    private String name;

    /**
     * Flag that determines if the holder is still active in the database.
     */
    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    private String metadata;

    @OneToMany(mappedBy = "holder")
    private Set<HoldersForItem> holderHoldersForItems = new HashSet<>();

}
