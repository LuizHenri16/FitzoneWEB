package com.mycompany.fitzoneweb.Enums;

public enum Access {
    TOTAL("Total"),
    PARCIAL("Parcial");

    private String value;

    Access(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
