CREATE INDEX ix_reservation_process_professional_date_status
    ON reservation_process (professional_id, appointment_date, status);
