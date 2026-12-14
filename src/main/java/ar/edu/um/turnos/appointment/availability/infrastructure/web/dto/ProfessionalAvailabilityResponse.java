package ar.edu.um.turnos.appointment.availability.infrastructure.web.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/** Every future slot of the date, each one carrying the status it currently has. */
public record ProfessionalAvailabilityResponse(
        long professionalId,
        LocalDate date,
        List<SlotResponse> slots) {

    public ProfessionalAvailabilityResponse {
        slots = List.copyOf(slots);
    }

    public record SlotResponse(LocalTime startTime, LocalTime endTime, String status) {
    }
}
