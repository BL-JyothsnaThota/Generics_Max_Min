package com.bridgelabz.generics;
public class MaximumInteger {

    public static Integer findMaximum(Integer a, Integer b, Integer c) {

        Integer max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        Integer num1 = 10;
        Integer num2 = 20;
        Integer num3 = 5;

        Integer max = findMaximum(num1, num2, num3);

        System.out.println("Maximum number is: " + max);
    }
}
