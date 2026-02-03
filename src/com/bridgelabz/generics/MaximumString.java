package com.bridgelabz.generics;
public class MaximumString {

    public static String findMaximum(String a, String b, String c) {

        String max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        // Test Case 1: Max at 1st position
        String s1 = "Peach";
        String s2 = "Apple";
        String s3 = "Banana";
        System.out.println("Maximum String is: " + findMaximum(s1, s2, s3));

        // Test Case 2: Max at 2nd position
        String s4 = "Apple";
        String s5 = "Peach";
        String s6 = "Banana";
        System.out.println("Maximum String is: " + findMaximum(s4, s5, s6));

        // Test Case 3: Max at 3rd position
        String s7 = "Apple";
        String s8 = "Banana";
        String s9 = "Peach";
        System.out.println("Maximum String is: " + findMaximum(s7, s8, s9));
    }
}
