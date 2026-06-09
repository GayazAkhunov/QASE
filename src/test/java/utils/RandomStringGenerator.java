package utils;

import java.util.Random;
import java.util.stream.Collectors;

public class RandomStringGenerator {
    public static String generateFourUppercaseLetters() {
        return new Random().ints(4, 'A', 'Z' + 1)
                .mapToObj(i -> String.valueOf((char) i))
                .collect(Collectors.joining());
    }
}