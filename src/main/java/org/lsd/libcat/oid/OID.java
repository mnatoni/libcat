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
package org.lsd.libcat.oid;

import lombok.Getter;

import java.io.Serializable;
import java.lang.management.ManagementFactory;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

/**
 * Manages the creation of efficient unique identifiers.
 *
 * <p>It was considered appropriate to use MongoDB ObjectId-like identifiers instead of the classic UUID, mainly
 * because, coteries paribus, they are shorter.</p>
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 * @see <a href="https://stackoverflow.com/questions/57419187">When should I use ObjectId vs UUID in MongoDB</a>
 */
public class OID implements Serializable {

    /**
     * Application server wide counter.
     */
    private static Short COUNTER = 0;

    /**
     * Increases the counter, resetting it if it reached the maximum value.
     *
     * @return {@link Short} the increased counter
     */
    private static Short incCounter() {
        if (COUNTER == Short.MAX_VALUE)
            COUNTER = 0;
        return ++COUNTER;
    }

    /**
     * Application server wide random number.
     */
    private static SecureRandom SECURE_RANDOM = null;

    /**
     * Generates random numbers.
     *
     * @return {@link Integer} a random integer
     */
    private static Integer mkChaos() {
        if (SECURE_RANDOM == null) {
            SECURE_RANDOM = new SecureRandom();
            SECURE_RANDOM.setSeed(new byte[]{42, 24, 12, 19, 70});
        }
        return SECURE_RANDOM.nextInt();
    }

    /**
     * The instant the identifier has been generated at.
     */
    @Getter
    private final Instant instant;

    /**
     * The process identifier the identifier has been generated in.
     */
    @Getter
    private final Integer pid;

    /**
     * Some chaos.
     */
    @Getter
    private final Integer entropy;

    /**
     * The counter the identifier has been generated at.
     */
    @Getter
    private final Short counter;

    /**
     * The identifier.
     */
    private final byte[] bytes;

    /**
     * Generates the identifier.
     */
    public OID() {
        instant = Instant.now();
        pid = Integer.parseInt(ManagementFactory.getRuntimeMXBean().getName().split("@")[0]);
        entropy = mkChaos();
        counter = incCounter();
        bytes = ByteBuffer.allocate(12)
                .putInt(Math.toIntExact(instant.getEpochSecond()))
                .put(ByteBuffer.allocate(4).putInt(pid).array(), 2, 2)
                .putInt(entropy)
                .putShort(counter)
                .array();
    } // ctor()

    /**
     * Builds an identifier from its byte array representation.
     *
     * <p>Since only a slice of the source process identifier is saved in the byte array, it is not possible to
     * restore it.</p>
     *
     * @param bytes the byte array representation of an identifier
     */
    public OID(byte[] bytes) {
        this.bytes = bytes;
        ByteBuffer buffer = ByteBuffer.wrap(bytes);
        this.instant = Instant.ofEpochMilli(buffer.getInt(0) * 1000L);
        this.pid = 0;   // the original process identifier part of the OID is not recoverable
        this.entropy = buffer.getInt(6);
        this.counter = buffer.getShort(10);
    } // ctor()

    /**
     * Converts the identifier in a human-readable string.
     *
     * @return {@link String} the identifier as a human-readable string
     */
    @Override
    public String toString() {
        return new String(Base64.getUrlEncoder().encode(bytes));
    } // toString()

    public static OID fromString(String s) {
        byte[] bytes = Base64.getDecoder().decode(s);
        return new OID(bytes);
    } // fromString()

} // OID
