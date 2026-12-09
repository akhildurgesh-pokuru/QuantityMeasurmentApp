package com.app.quantitymeasurement.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;
    private MockHttpServletRequest request;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
        request = new MockHttpServletRequest();
        request.setRequestURI("/api/v1/quantities/add");
    }

    @Test
    void testHandleQuantityError() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleQuantityError(new QuantityApiException("ADD Error: incompatible"), request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().status());
        assertEquals("Bad Request", response.getBody().error());
        assertEquals("ADD Error: incompatible", response.getBody().message());
        assertEquals("/api/v1/quantities/add", response.getBody().path());
        assertNotNull(response.getBody().timestamp());
    }

    @Test
    void testHandleInvalidArgument() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleInvalidArgument(new IllegalArgumentException("Target unit is required"), request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Target unit is required", response.getBody().message());
    }

    @Test
    void testHandleValidation() throws NoSuchMethodException {
        Method dummyMethod = GlobalExceptionHandlerTest.class.getDeclaredMethod("dummyTarget", String.class);
        MethodParameter parameter = new MethodParameter(dummyMethod, 0);
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult("target", "input");
        bindingResult.addError(new ObjectError("input", "First quantity is required"));

        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(parameter, bindingResult);
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = handler.handleValidation(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("First quantity is required", response.getBody().message());
    }

    @Test
    void testHandleUnexpected() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleUnexpected(new RuntimeException("Sensitive DB stack"), request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(500, response.getBody().status());
        assertEquals("An unexpected server error occurred", response.getBody().message());
    }

    @SuppressWarnings("unused")
    private void dummyTarget(String arg) {
    }
}
