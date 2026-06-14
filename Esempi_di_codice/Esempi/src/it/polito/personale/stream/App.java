package it.polito.personale.stream;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {

    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");

        // parola più frequente
        String parola = words.stream()
                .collect(Collectors.groupingBy(
                        s -> s,
                        Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(m -> m.getKey()).orElseGet(() -> null);

        // primo carattere ripetuto
        String input = "hello";

        int c = input.chars()
                .mapToObj(s -> (char) s)
                .collect(Collectors.groupingBy(
                        b -> b,
                        Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() > 0).findFirst().map(m -> m.getKey()).orElse(null);

        // unisco una lista di liste
        List<List<Integer>> listOfLists = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9));

        listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        // somma di tutti i numeri pari all'interno di liste di liste
        List<List<Integer>> listOfListsSom = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9));

        int sum = listOfListsSom.stream()
                .flatMap(List::stream)
                .filter(n -> n % 2 == 0)
                .collect(Collectors.summingInt(Integer::intValue));

        // parola più corta
        String inputString = "hello world this is a test";
        Stream.of(inputString.split(" "))
                .min(Comparator.comparing(String::length)).orElse("");
    }

}
