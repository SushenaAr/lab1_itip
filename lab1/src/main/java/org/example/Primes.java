package org.example;

import static java.lang.Math.sqrt;

public class Primes {
    public static void main(String[] args) {
        for (int i = 2; i < 100; i++) {
            if (new Primes().isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    public boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i < sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}