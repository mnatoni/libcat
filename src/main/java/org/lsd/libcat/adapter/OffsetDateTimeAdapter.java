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

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Adapter for using a date time type with offset in Jakarta JSON Bind.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
public class OffsetDateTimeAdapter implements JsonbAdapter<OffsetDateTime, String> {

    /**
     * Dates &ampM times are printed always following the STANDARD.
     */
    private static final String F_ISO8601 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";

    /**
     * Formatter.
     */
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern(F_ISO8601).withZone(ZoneId.systemDefault());

    /**
     * Translates an offset date time to a JSON property.
     *
     * @param odt {@link OffsetDateTime} the offset date time to translate
     * @return {@link String} the offset date time as a JSON property
     */
    @Override
    public String adaptToJson(OffsetDateTime odt) {
        return FORMATTER.format(odt);
    }

    /**
     * Translates a JSON property to a offset date time.
     *
     * @param json {@link String} the property to translate
     * @return {@link OffsetDateTime} an offset date time
     */
    @Override
    public OffsetDateTime adaptFromJson(String json) {
        return OffsetDateTime.parse(json);
    }

} // OffsetDateTimeAdapter
