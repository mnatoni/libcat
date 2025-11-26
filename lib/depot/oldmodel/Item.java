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

import jakarta.json.bind.annotation.JsonbSubtype;
import jakarta.json.bind.annotation.JsonbTypeInfo;

import java.time.ZonedDateTime;
import java.util.List;

/**
 * Library basic component.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@JsonbTypeInfo({
        @JsonbSubtype(alias = "book", type = Book.class),
        @JsonbSubtype(alias = "magazine", type = Magazine.class),
        @JsonbSubtype(alias = "album", type = Album.class),
        @JsonbSubtype(alias = "video", type = Video.class)
})
public abstract class Item {

    /**
     * Title of the item.
     */
    protected String title;

    /**
     * Publisher of the item.
     */
    protected String publisher;

    /**
     * The date the item has been published.
     */
    protected ZonedDateTime published;

    /**
     * A (even partial) list of languages the item has been authored in.
     */
    protected List<String> languages;

} // Item
