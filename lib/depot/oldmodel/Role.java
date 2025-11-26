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

import jakarta.validation.constraints.NotNull;

import java.util.HashMap;
import java.util.Map;

/**
 * Enumeration with the roles the users can assume against a given catalag.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
public enum Role {

    /**
     * A referrer is a user that merely crawls and reads a catalog.
     */
    Referrer("referrer"),

    /**
     * A maintainer feeds the catalog adding and updating item records.
     */
    Maintainer("maintainer"),

    /**
     * An owner is a maintainer that can appoint new referrers, maintainers and administrators.
     */
    Owner("owner");

    /**
     * Value-to-name mapping.
     */
    private static final Map<String, Role> V2N = new HashMap<>();

    static {
        for (Role i : values())
            V2N.put(i.value, i);
    }

    private final String value;

    /**
     * Constructor.
     *
     * @param v {@link String} the value as a string
     */
    Role(String v) {
        value = v;
    }

    /**
     * Creates an enumeration item from a string.
     *
     * @param value {@link String} the string
     * @return {@link Role} the related enumeration item (or null, if that item does not exist)
     */
    public static Role fromValue(@NotNull String value) {
        return V2N.get(value.toUpperCase());
    }

    /**
     * Gets the value of an enumeration item
     *
     * @return {@link String} the value of the current item
     */
    public String toValue() {
        for (Map.Entry<String, Role> entry : V2N.entrySet())
            if (entry.getValue() == this)
                return entry.getKey();
        return null;
    } // toValue()

} // Role
