package com.vaadin.starter.skeleton;


import com.vaadin.cdi.annotation.VaadinServiceEnabled;
import com.vaadin.cdi.annotation.VaadinSessionScoped;
import com.vaadin.flow.router.BeforeEvent;
import jakarta.annotation.Priority;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.Default;

@Default
@VaadinServiceEnabled
@VaadinSessionScoped
public class BeforeObserver2 {

    private boolean maintenanceModeEnabled = true;

    public void onBeforeEnter(@Observes @Priority(2) BeforeEvent event) {
        if (maintenanceModeEnabled) {
            event.rerouteTo("maintenance");
        }
    }
}
