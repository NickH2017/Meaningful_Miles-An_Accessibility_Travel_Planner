package com.meaningfulmiles.data;

import java.util.EnumMap;
import java.util.Map;

public record Hotel(
        String name,
        String location,
        String description,
        String highlights,
        Map<TravelerProfile, Integer> accessibilityScores
) {

    public int scoreFor(TravelerProfile profile) {
        return accessibilityScores.getOrDefault(profile, 0);
    }

    public static Hotel of(String name, String location, String description, String highlights,
                           int wheelchair, int lowStim, int familySupport, int seniorMobility) {
        Map<TravelerProfile, Integer> scores = new EnumMap<>(TravelerProfile.class);
        scores.put(TravelerProfile.WHEELCHAIR_USER, wheelchair);
        scores.put(TravelerProfile.LOW_STIMULATION, lowStim);
        scores.put(TravelerProfile.FAMILY_SUPPORT, familySupport);
        scores.put(TravelerProfile.SENIOR_MOBILITY, seniorMobility);
        return new Hotel(name, location, description, highlights, scores);
    }
}
