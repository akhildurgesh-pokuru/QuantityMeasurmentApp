package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.model.QuantityDTO;
import com.app.quantitymeasurement.model.QuantityMeasurementEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class QuantityMeasurementRepositoryTest {

    @Autowired
    private QuantityMeasurementRepository repository;

    @Test
    void testSaveAndCustomQueryMethods() {
        QuantityDTO feet = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO inches = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        QuantityDTO kg = new QuantityDTO(1.0, "KILOGRAM", "WeightUnit");

        QuantityMeasurementEntity cmp = new QuantityMeasurementEntity("COMPARE", feet, inches);
        cmp.setComparisonResult(true);
        repository.save(cmp);

        QuantityMeasurementEntity addOk = new QuantityMeasurementEntity("ADD", feet, inches);
        addOk.setQuantityResult(new QuantityDTO(2.0, "FEET", "LengthUnit"));
        repository.save(addOk);

        QuantityMeasurementEntity addErr = new QuantityMeasurementEntity("ADD", feet, kg);
        addErr.setErrorMessage("Incompatible measurement categories");
        repository.save(addErr);

        List<QuantityMeasurementEntity> adds = repository.findByOperation("ADD");
        assertEquals(2, adds.size());

        List<QuantityMeasurementEntity> lengths = repository.findByFirstType("LengthUnit");
        assertEquals(3, lengths.size());

        List<QuantityMeasurementEntity> errors = repository.findByErrorTrue();
        assertEquals(1, errors.size());
        assertEquals("Incompatible measurement categories", errors.get(0).getErrorMessage());

        assertEquals(1L, repository.countByOperationAndErrorFalse("ADD"));
        assertEquals(1L, repository.countByOperationAndErrorFalse("COMPARE"));
    }
}
