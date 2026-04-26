package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
      /*  Theory.createTheory();
        Theory.printTheory();

        Challenge.doubleNumbers();
        Challenge.filterEvenNumbers();
        Challenge.getNamesAndValues();*/
        Challenge.groupingByChallenge();

    }

    private static class Challenge {

        private static void doubleNumbers() {
            List<Integer> numbers = List.of(1,2,3,4,5);
            System.out.println(numbers.stream()
                    .map(i -> i*2)
                    .toList());
        }

        private static void filterEvenNumbers() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
            System.out.println(numbers.stream()
                    .filter(n -> n%2 == 0)
                    .toList());
        }

        private static void getNamesAndValues() {
            Map<String, Integer> scores = Map.of(
                    "Alice",85,
                    "Bob",90,
                    "Charles",99
            );

            System.out.println(scores.keySet().stream().toList());
            System.out.println(scores.values().stream().toList());
        }

        private static void groupingByChallenge() {
            List<String> words = List.of("apple", "banana", "apricot", "blueberry", "avocado");
            //group words by first letter
            System.out.println(words.stream()
                    .collect(Collectors.groupingBy(item -> item.charAt(0))));

            //Count how many words start with each letter.
            //{
            //  a = 3,
            //  b = 2
            //}
            System.out.println(words.stream()
                    .collect(Collectors.groupingBy(item -> item.charAt(0), Collectors.counting())));
        }
    }

    private static class Theory {
        private static final Map<String, String> theoryMap = new HashMap<>();

        private static void createTheory() {
            theoryMap.put("<R> Stream<R>", "This method works with ANY type R and returns a Stream of that type");
            theoryMap.put("Function<T,R>", "Input (T) -> Output (R)");
            theoryMap.put("Function<? super T, ? extends R>", """
                ? super T --> I accept T or anything above it (parent class)
                T = Integer , then allowed is <Integer,R> or <Number,R> or <Object,R>
                
                ? extends R --> I return R or anything below it (child class)
                R = Number, then valid return types are Integer, Double, Long
                """);
            theoryMap.put("Object::toString", """
                "shorter way to write a lambda"
                x -> x.toString() is basically Object::toString
                """);
        }

        private static void printTheory() {
            for(Map.Entry<String, String> entry : theoryMap.entrySet()) {
                System.out.println(entry.getKey() + " --> " + entry.getValue());
                System.out.println(" ");
            }
        }
    }
}