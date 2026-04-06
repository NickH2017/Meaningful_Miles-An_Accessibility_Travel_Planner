package com.meaningfulmiles.base.ui;

import com.meaningfulmiles.data.HotelService;
import com.meaningfulmiles.data.TravelerProfile;
import com.meaningfulmiles.base.ui.components.HotelCard;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Hotels | Meaningful Miles")
@Route(value = "hotels", layout = MainLayout.class)
public class HotelsView extends VerticalLayout {

    private final VerticalLayout hotelList = new VerticalLayout();
    private final HotelService hotelService;

    public HotelsView(HotelService hotelService) {
        this.hotelService = hotelService;

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        H2 heading = new H2("Accessible hotel finder");

        ComboBox<TravelerProfile> profileSelector = new ComboBox<>("Traveler profile");
        profileSelector.setItems(TravelerProfile.values());
        profileSelector.setItemLabelGenerator(TravelerProfile::getLabel);
        profileSelector.setValue(TravelerProfile.WHEELCHAIR_USER);
        profileSelector.addValueChangeListener(event -> refreshHotels(event.getValue()));

        ComboBox<String> sortByHotel = new ComboBox<>("Sort By");
        sortByHotel.setItems("Highest to Lowest","Lowest to Highest");

        HorizontalLayout filterSection = new HorizontalLayout();
        filterSection.setWidthFull();
        filterSection.addToStart(profileSelector);
        filterSection.addToEnd(sortByHotel);
        filterSection.setAlignItems(FlexComponent.Alignment.CENTER);
        filterSection.getStyle()
                .set("padding", "0.5rem 0")
                .set("border-bottom", "1px solid var(--lumo-contrast-10pct)");


        hotelList.setPadding(false);
        hotelList.setSpacing(true);
        hotelList.setWidthFull();

        add(heading, profileSelector, sortByHotel, hotelList);
        refreshHotels(profileSelector.getValue());
    }

    private void refreshHotels(TravelerProfile profile) {
        hotelList.removeAll();
        hotelService.findAll().stream()
                .map(hotel -> new HotelCard(hotel, profile))
                .forEach(hotelList::add);
    }
}
