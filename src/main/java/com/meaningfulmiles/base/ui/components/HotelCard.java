package com.meaningfulmiles.base.ui.components;

import com.meaningfulmiles.data.Hotel;
import com.meaningfulmiles.data.TravelerProfile;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.streams.DownloadHandler;
import com.vaadin.flow.theme.lumo.LumoUtility;

public class HotelCard extends Card {

    public HotelCard(Hotel hotel, TravelerProfile profile) {

        setWidth("80%");
        addClassNames(LumoUtility.Gap.SMALL);
        getStyle()
                .set("border", "1px solid var(--lumo-contrast-10pct)")
                .set("border-radius", "20px")
                .set("box-shadow", "0 8px 24px rgba(0,0,0,0.06)")
                .set("background", "var(--lumo-base-color)");

        DownloadHandler imageHandler = DownloadHandler.forClassResource(
                getClass(), "/images/beach-resort.jpg", "beach-resort.jpg");
        Image img = new Image(imageHandler, "");

        setMedia(img);
        addThemeVariants(CardVariant.LUMO_COVER_MEDIA,
                CardVariant.LUMO_HORIZONTAL);

        H3 name = new H3(hotel.name());
        name.getStyle().set("margin", "0");

        Span location = new Span(hotel.location());
        location.getStyle().set("color", "var(--lumo-secondary-text-color)");

        HorizontalLayout scoreRow = new HorizontalLayout();
        scoreRow.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);

        Span scoreBadge = new Span(hotel.scoreFor(profile) + "/100 accessibility score");
        scoreBadge.getStyle()
                .set("background", scoreColor(hotel.scoreFor(profile)))
                .set("color", "white")
                .set("padding", "0.5rem 0.85rem")
                .set("border-radius", "999px")
                .set("font-weight", "700");

        Span profileText = new Span("Based on: " + profile.getLabel());
        profileText.getStyle().set("font-size", "var(--lumo-font-size-s)");

        scoreRow.add(scoreBadge, profileText);

        Paragraph description = new Paragraph(hotel.description());
        Div highlights = new Div();
        Icon highlightIcon = VaadinIcon.USER_STAR.create();
        highlightIcon.setSize("14px");
        Span text = new Span("Highlights: " + hotel.highlights());
        highlights.add(highlightIcon, text);
        highlights.getStyle()
                .set("background", "var(--lumo-contrast-5pct)")
                .set("padding", "0.8rem")
                .set("border-radius", "14px")
                .set("font-size", "var(--lumo-font-size-s)")
                .set("display", "flex")
                .set("align-items", "center")
                .set("gap", "0.5rem");

        add(name, location, scoreRow, description, highlights);

        Button details = new Button("View Details");
        Button bookNow = new Button("Book Now");
        bookNow.setThemeVariants(ButtonVariant.LUMO_PRIMARY);

        addToFooter(details, bookNow);

    }

    private String scoreColor(int score) {
        if (score >= 90) {
            return "#2e7d32";
        }
        if (score >= 75) {
            return "#ef6c00";
        }
        if (score >= 50) {
            return "#FF0000";
        }
        return "#c62828";
    }
}
