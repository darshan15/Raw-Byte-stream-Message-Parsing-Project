package com.example.model;

import java.util.Arrays;

public class LTVField {
    private final int length;
    private final int tag;
    private final byte[] value;

    public LTVField(int length, int tag, byte[] value) {
        if (value == null) {
            throw new IllegalArgumentException("Value cannot be null");
        }
        if (length < 0 || length > value.length) {
            throw new IllegalArgumentException("Invalid length: " + length);
        }
        this.length = length;
        this.tag = tag;
        this.value = Arrays.copyOf(value, length);
    }

    public int getLength() {
        return length;
    }

    public int getTag() {
        return tag;
    }

    public byte[] getValue() {
        return Arrays.copyOf(value, value.length);
    }

    @Override
    public String toString() {
        return "LTVField{" +
                "length=" + length +
                ", tag=" + tag +
                ", value=" + Arrays.toString(value) +
                '}';
    }
}