package com.learning.advancejava.service;

import com.learning.advancejava.TestDrivenDevelopment.service.CalculationService;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

@DisplayName("Test Math operations in Calculator class")
@Slf4j
class CalculatorServiceTest {

    CalculationService calculator;
    /*
    * Understanding Test Lifecycle Annotation
    *
    * */
    @BeforeAll
    static void setup(){
        log.info("Executing @BeforeAll Method. Eg Database Connectivity");
    }

    @AfterAll
    static void cleanup(){
        log.info("Expecting @AfterAll Method. Eg Clean up purposes");
    }


    @BeforeEach
    void beforeEachTestMethod(){
        //Before each test method run, a calculator object will first be created
        calculator = new CalculationService();
        log.info("Executing @BeforeEach method");
    }

    @AfterEach
    void afterEachTestMethod(){
        log.info("This will be use if you want to run business logic after each test methods complete. " +
                "Close DB Connection");
    }
    @DisplayName("Test 6/3")
    @Test
    void sixDividedByTwo_shouldProduceExpectedResult() {
        log.info("Test 6/3");
        //Arrange / Given: This is where you prepare all the needed variables that are needed by the system to run and return expected result
//        CalculationService calculator = new CalculationService();

        //Act / When: Invoke the method through the actual testing and receive an acturl
        int result = calculator.integerDivision(6, 2);

        //Assert / Then: Validate return value that is tested
        assertEquals(3, result, "6 / 2 should equal 3");


    }

    @DisplayName("Division by Zero")
    @Test
    void invalidDivisionByZero_shouldThrowException() {
        log.info(("Division by Zero"));
//        CalculationService calculator = new CalculationService();

        assertThrows(
                ArithmeticException.class,
                () -> calculator.integerDivision(6, 0)
        );
    }

    @DisplayName("Test 10/5")
    @Test
    void fiveSubtractedFromTen_shouldProduceExpectedResult(){
        log.info(("Test 10/5"));
//        CalculationService calculator = new CalculationService();
        int result = calculator.integerSubtraction(10,5);
        assertEquals(5, result, ()->"10-5 Should be equal to 5");
    }

    /*
    * How to disable Unit Test: Comment Out the failing test. Comment the @Test
    * Our use the @Disabled
    * */
    @DisplayName("Division by Zero")
    @Disabled("This test need to be checkout later")
    @Test
    void testIntegerDivision_WhenDividendIsDivideByZero_shouldThrowArithmeticException(){
        log.error(("Division by Zero"));
        fail("Not implemented yet");

    }

    @DisplayName("Division by Zero2")
    @Test
    void testIntegerDivision_WhenDividendIsDivideByZero_shouldThrowArithmeticException2(){
        //Arrange
        int divideEnd = 4;
        int divisor = 0;
        String expectedExceptionMessage = "/ by zero";

        //Act
        ArithmeticException ex=  assertThrows(ArithmeticException.class, ()->{
            //Art
            calculator.integerDivision(divideEnd, divisor);
        }, "Division by Zero should have throw an Arithmetic Exception");

        assertEquals(expectedExceptionMessage, ex.getMessage(), "Unexpected exception message");
    }

    @DisplayName("Square root of a negative number")
    @Test
    void testShouldFail_WhenWeCallSquareRootOfaNegativeNumber(){
        //Arrange
        int number = -6;
        String expectedMessage = "Cannot calculate square root of negative number";

        //Art & Assert
        IllegalArgumentException actualException = assertThrows(IllegalArgumentException.class, ()->{
            calculator.squareRoot(number);
        }, "Square root of negative number should throw illegalArgumentException");

        //Assert
        assertEquals(expectedMessage, actualException.getMessage(), "Unexpected exception message");
    }

    //Adding argument to unit test
    @DisplayName("Test Integer Subtraction")
    @ParameterizedTest
    @MethodSource("IntegerSubtractionInputParameters")
    void integerSubtraction(int minend, int subend, int expectedResult){
        log.info("Running Test 33-1 = 32");
        int actualResult = calculator.integerSubtraction(minend, subend);

        assertEquals(expectedResult, actualResult, ()-> minend + " - " + subend + " did not produce " + expectedResult);
    }
    private static Stream<Arguments> IntegerSubtractionInputParameters(){
        return Stream.of(
                Arguments.of(33,1,32),
                Arguments.of(41,1,40),
                Arguments.of(44,1,43)

        );
    }


    @DisplayName("Test Integer Subtraction")
    @ParameterizedTest
//    @MethodSource("IntegerSubtractionInputParameters2")
    @CsvSource({
            "33,1,32",
            "41,1,40",
            "44,1,43"
    })
    void integerSubtraction2(int minend, int subend, int expectedResult){
        int actualResult = calculator.integerSubtraction(minend, subend);

        assertEquals(expectedResult, actualResult, ()-> minend + " - " + subend + " did not produce " + expectedResult);
    }
//    private static Stream<Arguments> IntegerSubtractionInputParameters2(){
//        return Stream.of(
//                Arguments.of(33,1,32),
//                Arguments.of(41,1,40),
//                Arguments.of(44,1,43)
//
//        );
//    }


    //Using the CSVFile source to test
    @DisplayName("Test Integer Subtraction")
    @ParameterizedTest
    @CsvFileSource(resources = "/integerSubtraction.csv")

    void integerSubtraction3(int minend, int subend, int expectedResult){
        int actualResult = calculator.integerSubtraction(minend, subend);
        assertEquals(expectedResult, actualResult, ()-> minend + " - " + subend + " did not produce " + expectedResult);
    }


    //ValueSource:

    @ParameterizedTest
    @ValueSource(strings = {"John", "Kai", "Leo"})
    void valueSourceDemonstration(String firstName){
        log.info("Print first name:{}", firstName);
        assertNotNull(firstName);
    }
}