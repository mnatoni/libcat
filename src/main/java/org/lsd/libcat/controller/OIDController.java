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

package org.lsd.libcat.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.lsd.libcat.oid.OID;

/**
 * Simple controller that exposes web services for getting object identifiers.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Path("oid")
@SuppressWarnings("unused") // this class is unused in the remaining source code by design
public class OIDController {

    /**
     * Generates and returns a new object identifier.
     *
     * @return {@link OID} the generated object identifier
     */
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public OID getOID() {
        return new OID();
    }

} // OIDController
