package com.bridgelabz.generics;
public class MaximumGeneric<T extends Comparable<T>> {

    private T a;
    private T b;
    private T c;

    // Parameterized Constructor
    public MaximumGeneric(T a, T b, T c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Static Generic Method
    public static <T extends Comparable<T>> T testMaximum(T a, T b, T c) {

        T max = a;

        if (b.compareTo(max) > 0) {
            max = b;
        }

        if (c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    // Instance Method calling static method
    public T testMaximum() {
        return MaximumGeneric.testMaximum(a, b, c);
    }

    public static void main(String[] args) {

        // Integer
        MaximumGeneric<Integer> intMax =
                new MaximumGeneric<>(10, 20, 5);
        System.out.println("Maximum Integer: " + intMax.testMaximum());

        // Float
        MaximumGeneric<Float> floatMax =
                new MaximumGeneric<>(10.5f, 20.2f, 15.8f);
        System.out.println("Maximum Float: " + floatMax.testMaximum());

        // String
        MaximumGeneric<String> stringMax =
                new MaximumGeneric<>("Apple", "Peach", "Banana");
        System.out.println("Maximum String: " + stringMax.testMaximum());
    }
}
