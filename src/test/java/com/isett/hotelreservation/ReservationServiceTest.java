package com.isett.hotelreservation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ReservationServiceTest {

    ReservationService service;

    @BeforeEach
    void setUp() {
        service = new ReservationService();
    }

    @Test
    @DisplayName("Séjour 3 nuits sans remise → prix plein")
    void calculerPrixTotal_sejourCourt_devraitAppliquerPrixPlein() {
        double resultat = service.calculerPrixTotal(100.0, 3);
        assertThat(resultat).isEqualTo(300.0);
    }
}