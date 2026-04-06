package com.meaningfulmiles.base.ui;

import com.vaadin.flow.component.Unit;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Home | Meaningful Miles")
@Route(value = "", layout = MainLayout.class)
public class HomeView extends VerticalLayout {

    public HomeView() {
        setSizeFull();
        setPadding(true);
        setSpacing(true);
        add(createHeroSection(), createFeatureCards());
    }

    private HorizontalLayout createHeroSection() {
        VerticalLayout intro = new VerticalLayout();
        intro.setSpacing(false);
        intro.setPadding(false);

        Span badge = new Span("OT-informed accessible travel prototype");
        badge.getStyle()
                .set("background", "var(--lumo-contrast-10pct)")
                .set("padding", "0.45rem 0.8rem")
                .set("border-radius", "999px")
                .set("font-weight", "600")
                .set("width", "fit-content");

        H1 title = new H1("Plan travel that fits the person, not just the destination.");
        Paragraph summary = new Paragraph(
                "Meaningful Miles helps travelers compare hotels, flights, and vehicles through an accessibility lens. " +
                        "Listings curated for all your travel needs."
        );

        summary.getStyle()
                .set("max-width", "48rem")
                .set("font-size", "var(--lumo-font-size-l)")
                .set("line-height", "1.7");

        Button hotelsButton = new Button("View hotels", e -> getUI().ifPresent(ui -> ui.navigate("hotels")));
        hotelsButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button flightsButton = new Button("View flights", e -> getUI().ifPresent(ui -> ui.navigate("flights")));

        HorizontalLayout actions = new HorizontalLayout(hotelsButton, flightsButton);

        intro.add(badge, title, summary, actions);
        intro.setAlignItems(Alignment.START);
        intro.setWidthFull();

        Div travelGraphic = new Div();
        travelGraphic.setWidth(100, Unit.PERCENTAGE);
        travelGraphic.getStyle()
                .set("min-height", "320px")
                .set("border-radius", "24px")
                .set("padding", "1.5rem")
                .set("display", "flex")
                .set("align-items", "end")
                .set("justify-content", "space-between")
                .set("background",
                        "linear-gradient(135deg, #6dd5ed 0%, #2193b0 35%, #ffe29f 100%)")
                .set("box-shadow", "0 20px 40px rgba(0,0,0,0.15)");

        Span emojis = new Span("✈️  🧳  🏖️  ♿  🚗");
        emojis.getStyle().set("font-size", "2.2rem");

        VerticalLayout graphicText = new VerticalLayout(
                new H3("Vacation-ready Planning"),
                new Paragraph("Every mile, made meaningful, for everyone")
        );
        graphicText.setPadding(false);
        graphicText.setSpacing(false);
        graphicText.getStyle()
                .set("background", "rgba(255,255,255,0.85)")
                .set("padding", "1rem")
                .set("border-radius", "18px")
                .set("max-width", "18rem");

        travelGraphic.add(emojis, graphicText);

        HorizontalLayout hero = new HorizontalLayout(intro, travelGraphic);
        hero.setWidthFull();
        hero.setDefaultVerticalComponentAlignment(Alignment.STRETCH);
        hero.expand(intro, travelGraphic);
        hero.getStyle()
                .set("background", "linear-gradient(180deg, var(--lumo-base-color), #f8fbff)")
                .set("border-radius", "24px")
                .set("padding", "1.2rem")
                .set("border", "1px solid var(--lumo-contrast-10pct)");
        return hero;
    }

    private HorizontalLayout createFeatureCards() {
        HorizontalLayout cards = new HorizontalLayout(
                createCard("Hotels", "Match properties to traveler needs with profile-based accessibility scores.", VaadinIcon.BUILDING.create()),
                createCard("Flights", "Booking with airline support, seat needs, and boarding notes.", VaadinIcon.AIRPLANE.create()),
                createCard("Vehicles", "List of rental or transport options such as transfers, lifts, and storage.", VaadinIcon.CAR.create())
        );
        cards.setWidthFull();
        cards.setDefaultVerticalComponentAlignment(Alignment.STRETCH);
        return cards;
    }

    private VerticalLayout createCard(String title, String description, com.vaadin.flow.component.Component icon) {
        H3 heading = new H3(title);
        Paragraph body = new Paragraph(description);

        VerticalLayout card = new VerticalLayout(icon, heading, body);
        card.setSpacing(false);
        card.setPadding(true);
        card.setWidthFull();
        card.getStyle()
                .set("border", "1px solid var(--lumo-contrast-10pct)")
                .set("border-radius", "20px")
                .set("background", "var(--lumo-base-color)")
                .set("box-shadow", "0 10px 24px rgba(0,0,0,0.06)");
        return card;
    }
}
