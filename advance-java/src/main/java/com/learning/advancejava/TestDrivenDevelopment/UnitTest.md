Unit Test: This is a test verify the behavior of the smallest testable part of an application,
typically a single function or method
Regression: It helps to make sure new code changes does not break existing code
Principle of writing Unit Test:
1. Fast: Unit test run fast
2. Independent: Unit tests are independent. It should not depend on the other
3. Repeatable: Unit tests are repeatable.
4. Self Validating: Unit test validate itself

Testing Pyramid:
3. End-to-End Testing: Testing software that runs from beginning to end
2. Integration Testing: Application code is tested without mocking database or HTTP connections. 
It communicates with internal or external system
1. Unit Testing

JUnit 5: It is the combination of 3 things
* JUnit Platform - The JUnit platform serves as a foundation for launching testing frameworks on the JVM
* JUnit Jupiter - 
* JUnit Vintage -  Test Engine to run JUnit 3 and JUnit4 base test

3 main session of a unit test
1. Arrange is also call Given
2. Act is also call When
3. Assert will be call Then


Different Testing Annotation
1. @BeforeAll: This will be executed before all test method. Use to prepare resources before any test method can be executed
Eg: Database connectivity
2. @AfterAll: This test method will be executed after all test method. Like clean up
3. @BeforeEach: Will execute before each unit test method. Eg: If all the test method create a new object
4. @AfterEach Will be executed after each unit test. For clean up purposes


@Annotation to Disable Unit Test: eg → @Disabled("This test need to be checkout later")

Input parameters:


@CSVSource Annotation: This annotation allows us to supply a list of arguments as comma separated values

@CSVFileSource : is a JUnit 5 parameterized testing annotation that lets you read test data from a CSV file instead of 
hardcoding values in your test.

@ValueSource: @ValueSource is a JUnit 5 parameterized testing annotation that lets you run the same test
multiple times using a single column of values.


@RepeatedTest(3) : This will allow the test to run 3x

How to run Unit Test In order
@TestMethodOrder is a JUnit 5 annotation that tells JUnit the order in which test methods should run.
@TestMethodOrder(MethodOrderer.OrderAnnotation.class): This execute the test base on their index


Order of Unit Test Class:

Test Driven Development (TDD):
1. Red: Write Unit Test that fails
2. Green: Write Application code to make Unit test pass
3. Refactor: Clean up. Improve Unit Test and Application Code
4. Repeat: Repeat above steps until all your functionality is implemented

Mockito: It is a testing framework created for Java. It allows us to easily create test doubles objects in Unit tests.
Test Doubles: An object that can ?
Eg: 1. Mock, 2. Fake, 3. Spy, 4. Stub
Mockito help us create fake and Mock object

Exception stubbing: 

How to stub void method.
Do Nothing

Calling Real Method:


Code Coverage:
Green Bar: Indicate Lines of code that were fully covered by unit test
Red Bar: Lines of code that were not covered
Orange: Means that lines that were partially covered


Jacoco Code Coverage:
Miss Instructions: This contains covered instructions (Green) and uncovered instruction(Red)
Cov: Contains the code that were covered
Miss Branch: These are the if conditions in the code and the switch branches
Cxty: This means cytramix complexity. It is a metrix that indicate the complexity of the code. 
Eg: If your code contains no control statemnet, the cytramix condition will be just one
If the method contains at least one if condition, the cytramix condition will be at least 2