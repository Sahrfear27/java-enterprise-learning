package com.learning.advancejava.service;

import com.learning.advancejava.TestDrivenDevelopment.service.CalculationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DemoRepeatedTest {

    private CalculationService calculator;

    @BeforeEach
    void beforeEachTestMethod() {
        calculator = new CalculationService();
        System.out.println("Executing @BeforeEach method");
    }

    @DisplayName("Division by zero")
    @RepeatedTest(3)
    void testIntegerDivision_WhenDivisorIsZero_ShouldThrowArithmeticException() {

        int dividend = 4;
        int divisor = 0;
        String expectedExceptionMessage = "/ by zero";

        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculator.integerDivision(dividend, divisor),
                "Division by zero should throw ArithmeticException"
        );

        assertEquals(
                expectedExceptionMessage,
                exception.getMessage(),
                "Unexpected exception message"
        );
    }
}