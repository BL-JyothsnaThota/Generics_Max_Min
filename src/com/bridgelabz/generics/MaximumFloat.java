package com.bridgelabz.generics;
public class MaximumFloat {

    public static Float findMaximum(Float a, Float b, Float c) {

        Float max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        // Test Case
        Float num1 = 10.5f;
        Float num2 = 20.2f;
        Float num3 = 15.8f;

        Float max = findMaximum(num1, num2, num3);

        System.out.println("Maximum Float value is: " + max);
    }
}
