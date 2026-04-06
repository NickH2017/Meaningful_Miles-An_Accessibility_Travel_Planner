package com.meaningfulmiles.base.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.HighlightConditions;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.menu.MenuConfiguration;
import com.vaadin.flow.server.menu.MenuEntry;
import com.vaadin.flow.theme.lumo.LumoUtility;

@Layout
public final class MainLayout extends AppLayout {

    public MainLayout() {
        setPrimarySection(Section.NAVBAR);

        DrawerToggle toggle = new DrawerToggle();

        H1 appName = new H1("Meaningful Miles");
        appName.getStyle()
                .set("font-size", "1.125rem")
                .set("margin", "0");

        Span subtitle = new Span("Accessible travel planning with profile-based recommendations");
        subtitle.getStyle()
                .set("color", "gray")
                .set("font-size", "12px");

        com.vaadin.flow.component.orderedlayout.VerticalLayout titleWrapper =
                new com.vaadin.flow.component.orderedlayout.VerticalLayout(appName, subtitle);
        titleWrapper.setPadding(false);
        titleWrapper.setSpacing(false);
        titleWrapper.getStyle().set("line-height", "1.2");

        addToNavbar(toggle, titleWrapper);

        SideNav nav = createNavigation();
        nav.getStyle().set("margin", "var(--vaadin-gap-s)");

        Scroller scroller = new Scroller(nav);
        addToDrawer(scroller);
    }

    private SideNav createNavigation() {
        SideNav nav = new SideNav();

        nav.addItem(
                createNavItem("Home", HomeView.class, VaadinIcon.HOME),
                createNavItem("Hotels", HotelsView.class, VaadinIcon.BUILDING),
                createNavItem("Flights", FlightsView.class, VaadinIcon.AIRPLANE),
                createNavItem("Vehicles", VehiclesView.class, VaadinIcon.CAR)
        );

        return nav;
    }

    private SideNavItem createNavItem(String label,
                                      Class<? extends Component> navigationTarget,
                                      VaadinIcon icon) {
        return new SideNavItem(label, navigationTarget, icon.create());
    }
}

