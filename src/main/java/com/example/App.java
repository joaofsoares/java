package com.example;

import java.util.List;

public class App {
    public static void main(String[] args) {
        final var numbers = List.of(1, 2, 3, 2, 1, 4, 5, 4, 5);

        var answer = 0;

        for (int n : numbers) {
            answer ^= n;
        }

        System.out.println("answer: " + answer);
    }
}
