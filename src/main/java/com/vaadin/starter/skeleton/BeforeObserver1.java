package com.vaadin.starter.skeleton;

import com.vaadin.cdi.annotation.VaadinServiceEnabled;
import com.vaadin.cdi.annotation.VaadinSessionScoped;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.Location;
import com.vaadin.flow.router.RouteConfiguration;
import jakarta.annotation.Priority;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.Default;

@Default
@VaadinServiceEnabled
@VaadinSessionScoped
public class BeforeObserver1 {

    public void onBeforeEnter(@Observes @Priority(1) BeforeEvent event) {
        RouteConfiguration configuration = RouteConfiguration.forSessionScope();
        Class<? extends Component> navigationTarget = this.getByLocation(configuration, event.getLocation());
        if (navigationTarget == null) {
            this.handleNullNavigationTarget(event);
        }
    }

    public Class<? extends Component> getByLocation(RouteConfiguration configuration, Location location) {
        return configuration.getRoute(location.getPath()).orElse(null);
    }

    private void handleNullNavigationTarget(BeforeEvent event) {
        event.forwardTo("/");
    }

}
