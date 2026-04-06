package com.meaningfulmiles.base.ui;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Flights | Meaningful Miles")
@Route(value = "flights", layout = MainLayout.class)
public class FlightsView extends VerticalLayout {

    public FlightsView() {
        setPadding(true);
        setSpacing(true);
        add(
                new H2("Flights"),
                new Paragraph("Airlines, nonstop status, boarding support, wheelchair handling notes, and sensory considerations.")
        );
    }
}
