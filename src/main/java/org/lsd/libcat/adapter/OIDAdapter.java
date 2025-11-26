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
package org.lsd.libcat.adapter;

import jakarta.json.bind.adapter.JsonbAdapter;
import jakarta.validation.constraints.NotNull;
import org.lsd.libcat.oid.OID;

/**
 * Adapter for using object identifiers as identifiers for any type of object, with Jakarta that seamlessly translates
 * them from and to strings.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
public class OIDAdapter implements JsonbAdapter<OID, String> {

    /**
     * Translates an object identifier to a JSON property.
     *
     * @param oid {@link OID} the object identifier to translate
     * @return {@link String} the object identifier as a JSON property
     */
    @Override
    public String adaptToJson(@NotNull OID oid) {
        return oid.toString();
    } // adaptToJson()

    /**
     * Translates a JSON property to an object identifier.
     *
     * @param oid {@link String} the property to translate
     * @return {@link OID} an object identifier
     */
    @Override
    public OID adaptFromJson(@NotNull String oid) {
        return OID.fromString(oid);
    } // adaptFromJson()

} // OIDAdapter
