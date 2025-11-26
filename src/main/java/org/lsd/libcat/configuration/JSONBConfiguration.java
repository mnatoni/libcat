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
package org.lsd.libcat.configuration;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import jakarta.json.bind.config.BinaryDataStrategy;
import jakarta.json.bind.config.PropertyNamingStrategy;
import jakarta.ws.rs.ext.ContextResolver;
import jakarta.ws.rs.ext.Provider;
import org.lsd.libcat.adapter.InstantAdapter;
import org.lsd.libcat.adapter.OIDAdapter;
import org.lsd.libcat.adapter.OffsetDateTimeAdapter;

import java.util.Locale;

/**
 * Application wide configurator for the Jakarta JSONB object mapper.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@Provider
@SuppressWarnings("unused") // this class is unused in the remaining source code by design
public class JSONBConfiguration implements ContextResolver<Jsonb> {

    /**
     * The object mapper to configure.
     */
    private final Jsonb jsonb;

    /**
     * Constructor.
     */
    public JSONBConfiguration() {
        JsonbConfig config = new JsonbConfig()
                // data will be serialized  with line feeds and indentation
                .withFormatting(true)
                // date format complies with ISO 8601
                .withDateFormat("YYYY-MM-DD", Locale.getDefault())
                // the property name is transformed to lower case with dashes
                .withPropertyNamingStrategy(PropertyNamingStrategy.IDENTITY)
                // binary data is encoded using the Base64 encoding scheme as specified in RFC 4648 and RFC 2045
                .withBinaryDataStrategy(BinaryDataStrategy.BASE_64)
                // adapter for the object identifiers
                .withAdapters(new OIDAdapter())
                // adapter for the instants
                .withAdapters(new InstantAdapter())
                // adapter for the offset date time
                .withAdapters(new OffsetDateTimeAdapter())
                // usual encoding for i18n'd applications
                .withEncoding("UTF-8");
        jsonb = JsonbBuilder.create(config);
    } // ctor()

    /**
     * Context getter.
     *
     * @param klazz {@link Class} the class of object for which a context is desired
     * @return {@link Jsonb} the configured object mapper
     */
    @Override
    public Jsonb getContext(Class<?> klazz) {
        return jsonb;
    }

} // JSONBConfiguration