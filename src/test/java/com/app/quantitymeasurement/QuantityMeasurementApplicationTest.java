package com.app.quantitymeasurement;

import com.app.quantitymeasurement.controller.QuantityMeasurementRestController;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepository;
import com.app.quantitymeasurement.service.QuantityMeasurementSpringService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class QuantityMeasurementApplicationTest {

    @Autowired
    private QuantityMeasurementRestController controller;

    @Autowired
    private QuantityMeasurementSpringService service;

    @Autowired
    private QuantityMeasurementRepository repository;

    @Test
    void contextLoadsAndBeansAreWired() {
        assertNotNull(controller);
        assertNotNull(service);
        assertNotNull(repository);
    }
}
