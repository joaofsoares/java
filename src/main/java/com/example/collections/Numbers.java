package com.example.collections;

import java.util.List;

public class Numbers {

    public int findOddOccurency(final List<Integer> numbers) {
        return numbers
                .stream()
                .reduce((acc, x) -> acc ^= x)
                .orElseThrow();
    }
}
