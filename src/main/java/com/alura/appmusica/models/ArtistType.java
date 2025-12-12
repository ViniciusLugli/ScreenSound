package com.alura.appmusica.models;

public enum ArtistType {
    SOLO("Solo"),
    DUO("Dupla"),
    BAND("Banda");

    private String type;

    ArtistType(String type) {
        this.type = type;
    }

    public static ArtistType fromString(String type) {
        for (ArtistType artistType : ArtistType.values()) {
            if (artistType.type.equalsIgnoreCase(type)) {
                return artistType;
            }
        }
        throw new IllegalArgumentException("Invalid category");
    }
}
