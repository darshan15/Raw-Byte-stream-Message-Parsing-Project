package com.example.model;

import java.util.List;

public class LTVMessage {
    private final List<LTVField> fields;

    public LTVMessage(List<LTVField> fields) {
        this.fields = fields;
    }

    public List<LTVField> getFields() {
        return fields;
    }

    @Override
    public String toString() {
        return "LTVMessage{" +
                "fields=" + fields +
                '}';
    }
}