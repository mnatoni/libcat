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
package org.lsd.libcat.utils;

import lombok.Getter;

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Arrays;
import java.util.Base64;
import java.util.Objects;

/**
 * An almost unique identifier built with a little more caution than UUIDs.
 *
 * @author mnatoni
 * @version 0.8.0
 * @since 0.8.0
 */
public class ObjectId {

    /**
     * The application wide counter.
     */
    private static Short COUNTER = 0;

    /**
     * Increases the counter until it reaches the maximum value, then sets it to zero.
     *
     * @return {@link Short} the counter after the increment
     */
    private static Short incCounter() {
        if (COUNTER == Short.MAX_VALUE)
            COUNTER = 0;
        return ++COUNTER;
    }

    /**
     * A secure random number generator.
     */
    private static SecureRandom SECURE_RANDOM = null;

    /**
     * Creates a little bit of entropy.
     *
     * @return {@link Integer} a random number
     */
    private static Integer createEntropy() {

        if (SECURE_RANDOM == null) {
            SECURE_RANDOM = new SecureRandom();
            SECURE_RANDOM.setSeed(System.currentTimeMillis());
        }
        return SECURE_RANDOM.nextInt();
    } // createEntropy()

    /**
     * The instant the OID has been created (first four bytes of the OID).
     */
    @Getter
    private final Instant instant;

    /**
     * The lower part of the number of the thread the OID has been created into (the next two bytes of the OID).
     */
    @Getter
    private final Short tid;

    /**
     * The little bit of entropy inserted in the OID (the next four bytes of the OID).
     */
    @Getter
    private final Integer entropy;

    /**
     * The counter of the OIDs (the last two bytes in the OID).
     */
    @Getter
    private final Short counter;

    /**
     * The OID as an array of bytes.
     */
    @Getter
    private final byte[] bytes;

    /**
     * Empty constructor: Generates the OID from the scratch.
     */
    public ObjectId() {
        this.instant = Instant.now();
        this.tid = ((Long)Thread.currentThread().threadId()).shortValue();
        this.entropy = createEntropy();
        this.counter = incCounter();
        this.bytes = compute(this.instant, Thread.currentThread().threadId(), this.entropy, this.counter);
    } // ctor()

    /**
     * Constructor.
     *
     * @param instant {@link Instant} the instant the OID has been created
     * @param tid {@link Long} the number of the thread the OID has been created into
     * @param entropy {@link Integer} the little bit of entropy inserted in the OID
     * @param counter {@link Short} the counter of the OIDs
     */
    public ObjectId(Instant instant, Long tid, Integer entropy, Short counter) {
        this.instant = instant;
        this.tid = tid.shortValue();
        this.entropy = entropy;
        this.counter = counter;
        this.bytes = compute(instant, tid, entropy, counter);
    } // ctor()

    /**
     * Constructor.
     *
     * @param oid {@link String} a string containing an object identifier
     */
    public ObjectId(String oid) {
        bytes = Base64.getUrlDecoder().decode(oid);
        ByteBuffer bb = ByteBuffer.wrap(bytes);
        this.instant = Instant.ofEpochSecond(bb.getInt());
        this.tid = bb.getShort();
        this.entropy = bb.getInt();
        this.counter = bb.getShort();
    } // ctor()

    @Override
    public String toString() {
        return new String(Base64.getUrlEncoder().encode(bytes));
    } // toString()

    @Override
    public boolean equals(Object oid) {
        //return (oid instanceof ObjectId) && Arrays.equals(((ObjectId) oid).getBytes(), this.bytes);
        return (oid instanceof  ObjectId) && Objects.equals(this.counter, ((ObjectId) oid).getCounter());
    } // equals()

    /**
     * Computes the byte array of the object identifiers from the basic data.
     *
     * @param instant {@link Instant} the instant the OID has been created
     * @param tid {@link Long} the number of the thread the OID has been created into
     * @param entropy {@link Integer} the little bit of entropy inserted in the OID
     * @param counter {@link Short} the counter of the OIDs
     * @return the representation of the object identifier as an array of bytes
     */
    private byte[] compute(Instant instant, Long tid, Integer entropy, Short counter) {
        return ByteBuffer.allocate(12)
                .putInt(Math.toIntExact(Math.toIntExact(instant.getEpochSecond())))
                .put(ByteBuffer.allocate(4).putInt(tid.shortValue()).array(), 2, 2)
                .putInt(entropy)
                .putShort(counter)
                .array();
    } // compute()

} // ObjectID