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

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Book library item.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Book extends Item {

    /**
     * Ten digit long old styled ISBN.
     */
    private String isbn10;

    /**
     * Thirteen digit long new styled ISBN.
     */
    private String isbn13;

    /**
     * List of the authors of the book.
     */
    private List<String> authors;

    /**
     * The type of the cover of the book.
     */
    private BookCover bookCover;

} // Book
