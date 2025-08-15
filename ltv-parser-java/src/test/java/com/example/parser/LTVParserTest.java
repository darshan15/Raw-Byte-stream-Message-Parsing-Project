package com.example.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.model.LTVField;
import com.example.model.LTVMessage;

import static org.junit.jupiter.api.Assertions.*;

public class LTVParserTest {
    private LTVParser parser;

    @BeforeEach
    void setUp() {
        parser = new LTVParser();
    }

    @Test
    void testParseSingleLTVField() throws ParseException {
        // Test 1
        // Length: 3 (0,0,0,3), Tag: 1 (0,0,0,1), Value: 'A','B','C'
        byte[] byteStream = new byte[] { 0, 0, 0, 3, 0, 0, 0, 1, 0x41, 0x42, 0x43 };
        LTVMessage message = parser.parse(byteStream);

        assertEquals(1, message.getFields().size());
        LTVField field = message.getFields().get(0);
        assertEquals(3, field.getLength());
        assertEquals(1, field.getTag());
        assertEquals("ABC", new String(field.getValue()));
    }

    @Test
    void testParseMultipleLTVFields() throws ParseException {
        // Test 2
        // Field 1: Length 1, Tag 1, Value 'A'
        // Field 2: Length 2, Tag 2, Value 'B','C'
        byte[] byteStream = new byte[] {
                0, 0, 0, 1, 0, 0, 0, 1, 0x41,
                0, 0, 0, 2, 0, 0, 0, 2, 0x42, 0x43
        };
        LTVMessage message = parser.parse(byteStream);

        assertEquals(2, message.getFields().size());
        assertEquals("A", new String(message.getFields().get(0).getValue()));
        assertEquals("BC", new String(message.getFields().get(1).getValue()));
    }

    @Test
    void testMalformedStream() {
        // Test 3
        // Not enough bytes for length/tag/value
        byte[] byteStream = new byte[] { 0, 0, 0, 2, 0, 0, 0, 1 };
        assertThrows(ParseException.class, () -> parser.parse(byteStream));
    }

    @Test
    void testInvalidLength() {
        // Test 4
        // Length exceeds available data
        byte[] byteStream = new byte[] { 0, 0, 0, 5, 0, 0, 0, 1, 0x41 };
        assertThrows(ParseException.class, () -> parser.parse(byteStream));
    }
}