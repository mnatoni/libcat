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
 * Type of the cover of the book.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
public enum BookCover {

    /**
     * A paperback (softcover, softback) book is one with a thick paper or paperboard cover, also known as wrappers, and
     * often held together with glue rather than stitches or staples.  In contrast, hardback (hardcover) books are bound
     * with cardboard covered with cloth, leather, paper, or plastic.
     */
    Paperback("paperback"),

    /**
     * A hardcover, hard cover, or hardback (also known as hardbound, and sometimes as casebound) book is one bound with
     * rigid protective covers (typically of binder's board or heavy paperboard covered with buckram or other cloth,
     * heavy paper, or occasionally leather).
     */
    Hardcover("hardcover");

    /**
     * Value-to-name mapping.
     */
    private static final Map<String, BookCover> V2N = new HashMap<>();

    static {
        for (BookCover i : values())
            V2N.put(i.value, i);
    }

    private final String value;

    /**
     * Constructor.
     *
     * @param v {@link String} the value as a string
     */
    BookCover(String v) {
        value = v;
    }

    /**
     * Creates an enumeration item from a string.
     *
     * @param value {@link String} the string
     * @return {@link BookCover} the related enumeration item (or null, if that item does not exist)
     */
    public static BookCover fromValue(@NotNull String value) {
        return V2N.get(value.toUpperCase());
    }

    /**
     * Gets the value of an enumeration item
     *
     * @return {@link String} the value of the current item
     */
    public String toValue() {
        for (Map.Entry<String, BookCover> entry : V2N.entrySet())
            if (entry.getValue() == this)
                return entry.getKey();
        return null;
    } // toValue()

} // BookCover
