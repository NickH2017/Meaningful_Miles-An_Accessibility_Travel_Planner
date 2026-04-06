package com.meaningfulmiles.data;

public enum TravelerProfile {
    WHEELCHAIR_USER("Wheelchair User"),
    LOW_STIMULATION("Low-Stimulation Traveler"),
    FAMILY_SUPPORT("Traveler with Family Support"),
    SENIOR_MOBILITY("Older Adult with Mobility Needs");

    private final String label;

    TravelerProfile(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
