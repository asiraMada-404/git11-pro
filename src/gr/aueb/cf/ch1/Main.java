package gr.aueb.cf.ch1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int sum = add(a, b);
        System.out.printf("The sum is: %d", sum);
    }

    public static int add(int a, int b) {
        return a + b;
    }
}

