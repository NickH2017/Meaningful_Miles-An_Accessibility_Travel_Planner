package com.meaningfulmiles.data;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    public List<Hotel> findAll() {
        return List.of(
                Hotel.of(
                        "Gulf Breeze Resort",
                        "Clearwater Beach, Florida",
                        "Beachside property with wider room layouts, elevator access, and a quieter courtyard wing.",
                        "Roll-in shower rooms, beach wheelchair partner access, and calm early check-in requests.",
                        92, 78, 88, 90
                ),
                Hotel.of(
                        "Sunset Harbor Suites",
                        "Daytona Beach, Florida",
                        "Boutique stay near downtown attractions with step-free entry and a walkable waterfront setting.",
                        "Grab bars in select bathrooms, valet drop-off, visual wayfinding, and family suite options.",
                        84, 75, 91, 87
                ),
                Hotel.of(
                        "Mickel & Friends Hotel",
                        "Orlando, Florida",
                        "Convenient location for theme park travel with shuttle support and accessible lobby circulation.",
                        "Accessible shuttles by request, fridge for medication storage, quieter top-floor rooms available.",
                        80, 69, 94, 82
                ),
                Hotel.of(
                        "Capybara Lounge",
                        "Orlando, Florida",
                        "Capybara themed property with accessible ramps and convenient location to Capybara Wildlife Sanctuary ",
                        "Accessible areas with Giant capybaras",
                        60, 30, 90, 91
                )
        );
    }
}
