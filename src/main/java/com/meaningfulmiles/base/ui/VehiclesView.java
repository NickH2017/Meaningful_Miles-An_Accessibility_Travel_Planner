package com.meaningfulmiles.base.ui;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Vehicles | Meaningful Miles")
@Route(value = "vehicles", layout = MainLayout.class)
public class VehiclesView extends VerticalLayout {

    public VehiclesView() {
        setPadding(true);
        setSpacing(true);
        add(
                new H2("Vehicles"),
                new Paragraph("Rental vehicles with transfer height notes, wheelchair lift access, trunk space, and caregiver seating details.")
        );
    }
}
