package ar.edu.um.turnos.appointment.availability.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

import ar.edu.um.turnos.appointment.shared.domain.model.SlotOccupancy;

/** A generated slot together with the occupancy reported for it. */
public record AvailabilitySlot(AppointmentSlot slot, SlotOccupancy status) {

    public AvailabilitySlot {
        Objects.requireNonNull(slot, "Slot is required.");
        Objects.requireNonNull(status, "Slot status is required.");
    }

    public LocalDate date() {
        return slot.date();
    }

    public LocalTime startTime() {
        return slot.startTime();
    }

    public LocalTime endTime() {
        return slot.endTime();
    }
}
