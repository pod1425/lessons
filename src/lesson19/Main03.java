package lesson19;

import java.util.Optional;

public class Main03 {
    public static void main(String[] args) {
        Optional<String> optional = Optional.of("Hello");

        System.out.println(optional.isPresent());
        System.out.println(optional.isEmpty());
        System.out.println(optional.get());
        optional = Optional.empty();
        System.out.println(optional.isPresent());
        System.out.println(optional.isEmpty());
        System.out.println(optional.get());
    }
}
