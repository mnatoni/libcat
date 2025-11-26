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

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

public class OIDCreator {

    private static Short COUNTER = 0;

    private static Short incCounter() {
        if (COUNTER == Short.MAX_VALUE)
            COUNTER = 0;
        return ++COUNTER;
    } // incCounter()

    private static SecureRandom SECURE_RANDOM = null;

    private static Integer getEntropy() {
        if (SECURE_RANDOM == null) {
            SECURE_RANDOM = new SecureRandom();
            SECURE_RANDOM.setSeed(new byte[]{42, 24, 12, 19, 70});
        }
        return SECURE_RANDOM.nextInt();
    } // getEntropy()

    private static Integer getThreadId() {
        return Math.toIntExact(Thread.currentThread().threadId());
    } // getThreadId()

    private static Integer getTimestamp() {
        return Math.toIntExact(Instant.now().getEpochSecond());
    }

    public static String create() {
        byte[] bytes = ByteBuffer.allocate(12)
                .putInt(Math.toIntExact(getTimestamp()))
                .put(ByteBuffer.allocate(4).putInt(getThreadId()).array(), 2, 2)
                .putInt(getEntropy())
                .putShort(incCounter())
                .array();
        return new String(Base64.getUrlEncoder().encode(bytes));
    } // create()

} // OIDCreator
