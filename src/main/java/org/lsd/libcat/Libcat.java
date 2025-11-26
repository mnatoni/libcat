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
package org.lsd.libcat;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Application programming interface entry point.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@ApplicationPath("api")
@SuppressWarnings("unused") // this class is unused in the remaining source code by design
public class Libcat extends Application {
} // Libcat
