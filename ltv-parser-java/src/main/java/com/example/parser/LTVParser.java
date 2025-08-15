package com.example.parser;

import com.example.model.LTVField;
import com.example.model.LTVMessage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

public class LTVParser {

    public LTVMessage parse(byte[] byteStream) throws ParseException {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(byteStream);
        List<LTVField> fields = new ArrayList<>();

        while (inputStream.available() > 0) {
            LTVField field = parseField(inputStream);
            fields.add(field);
        }

        return new LTVMessage(fields);
    }

    private LTVField parseField(ByteArrayInputStream inputStream) throws ParseException {
        int length = readLength(inputStream);
        int tag = readTag(inputStream);
        byte[] value = readValue(inputStream, length);

        return new LTVField(length, tag, value);
    }

    private int readLength(ByteArrayInputStream inputStream) throws ParseException {
        if (inputStream.available() < 4) {
            throw new ParseException("Insufficient data for length field");
        }
        byte[] lengthBytes = new byte[4];
        inputStream.read(lengthBytes, 0, 4);
        return byteArrayToInt(lengthBytes);
    }

    private int readTag(ByteArrayInputStream inputStream) throws ParseException {
        if (inputStream.available() < 4) {
            throw new ParseException("Insufficient data for tag field");
        }
        byte[] tagBytes = new byte[4];
        inputStream.read(tagBytes, 0, 4);
        return byteArrayToInt(tagBytes);
    }

    private byte[] readValue(ByteArrayInputStream inputStream, int length) throws ParseException {
        if (inputStream.available() < length) {
            throw new ParseException("Insufficient data for value field");
        }
        byte[] value = new byte[length];
        inputStream.read(value, 0, length);
        return value;
    }

    private int byteArrayToInt(byte[] bytes) {
        return ((bytes[0] & 0xFF) << 24) | ((bytes[1] & 0xFF) << 16) | ((bytes[2] & 0xFF) << 8) | (bytes[3] & 0xFF);
    }
}