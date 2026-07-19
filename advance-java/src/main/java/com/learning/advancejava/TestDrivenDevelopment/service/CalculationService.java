package com.learning.advancejava.TestDrivenDevelopment.service;

public class CalculationService {

    public int integerDivision(int dividend, int divisor) {
        return dividend / divisor;
    }

    public int integerSubtraction(int numA, int numB) {
        return numA - numB;
    }

    public void squareRoot(double number){
        if(number < 0){
            throw new IllegalArgumentException("Cannot calculate square root of negative number");
        }
    }

}
