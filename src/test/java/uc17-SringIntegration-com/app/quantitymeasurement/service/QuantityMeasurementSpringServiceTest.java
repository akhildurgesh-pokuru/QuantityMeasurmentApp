package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.exception.QuantityApiException;
import com.app.quantitymeasurement.model.QuantityDTO;
import com.app.quantitymeasurement.model.QuantityMeasurementDTO;
import com.app.quantitymeasurement.model.QuantityMeasurementEntity;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuantityMeasurementSpringServiceTest {

    @Mock
    private QuantityMeasurementRepository repository;

    private QuantityMeasurementSpringService service;

    @BeforeEach
    void setUp() {
        service = new QuantityMeasurementSpringService(repository);
    }

    @Test
    void testCompareConvertAddSubtractDivide() {
        when(repository.save(any(QuantityMeasurementEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        QuantityDTO oneFoot = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO twelveInches = new QuantityDTO(12.0, "INCHES", "LENGTH");

        QuantityMeasurementDTO cmp = service.compare(oneFoot, twelveInches);
        assertEquals(Boolean.TRUE, cmp.comparisonResult());
        assertFalse(cmp.error());

        QuantityMeasurementDTO conv = service.convert(oneFoot, "INCHES");
        assertEquals(12.0, conv.resultQuantityDTO().value(), 1e-6);
        assertEquals("INCHES", conv.resultQuantityDTO().unit());

        QuantityMeasurementDTO added = service.add(oneFoot, twelveInches, null);
        assertEquals(2.0, added.resultQuantityDTO().value(), 1e-6);
        assertEquals("FEET", added.resultQuantityDTO().unit());

        QuantityMeasurementDTO subtracted = service.subtract(
                new QuantityDTO(2.0, "FEET", "LengthUnit"),
                twelveInches,
                "INCHES");
        assertEquals(12.0, subtracted.resultQuantityDTO().value(), 1e-6);
        assertEquals("INCHES", subtracted.resultQuantityDTO().unit());

        QuantityMeasurementDTO divided = service.divide(
                new QuantityDTO(1.0, "LITRE", "VolumeUnit"),
                new QuantityDTO(500.0, "MILLILITRE", "VOLUME"));
        assertEquals(2.0, divided.scalarResult(), 1e-6);

        verify(repository, times(5)).save(any(QuantityMeasurementEntity.class));
    }

    @Test
    void testErrorsSaveFailureEntityAndThrowQuantityApiException() {
        when(repository.save(any(QuantityMeasurementEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        QuantityDTO length = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO weight = new QuantityDTO(1.0, "KILOGRAM", "WeightUnit");
        QuantityDTO temp = new QuantityDTO(10.0, "CELSIUS", "TemperatureUnit");

        assertThrows(QuantityApiException.class, () -> service.compare(length, weight));
        assertThrows(QuantityApiException.class, () -> service.add(temp, temp, "CELSIUS"));

        verify(repository, times(2)).save(argThat(QuantityMeasurementEntity::isError));
    }

    @Test
    void testHistoryAndCountQueries() {
        QuantityDTO oneKg = new QuantityDTO(1.0, "KILOGRAM", "WeightUnit");
        QuantityMeasurementEntity weightEntity = new QuantityMeasurementEntity("CONVERT", oneKg, null);
        weightEntity.setQuantityResult(new QuantityDTO(1000.0, "GRAM", "WeightUnit"));

        QuantityMeasurementEntity errorEntity = new QuantityMeasurementEntity("DIVIDE", oneKg, null);
        errorEntity.setErrorMessage("Divide failed");

        when(repository.findByOperation("CONVERT")).thenReturn(List.of(weightEntity));
        when(repository.findAll()).thenReturn(List.of(weightEntity));
        when(repository.countByOperationAndErrorFalse("CONVERT")).thenReturn(1L);
        when(repository.findByErrorTrue()).thenReturn(List.of(errorEntity));

        assertEquals(1, service.getHistory("convert").size());
        assertEquals(1, service.getByType("WEIGHT").size());
        assertEquals(1, service.getByType("WeightUnit").size());
        assertEquals(1L, service.countSuccessful("convert"));
        assertEquals(1, service.getErrors().size());
    }
}
