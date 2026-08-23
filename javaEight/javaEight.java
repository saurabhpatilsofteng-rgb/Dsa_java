package javaEight;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class javaEight {

    // 1. Find duplicate elements using Stream
    static void findDuplicates(List<Integer> numbers) {

        System.out.println("1. Duplicate Elements:");

        Set<Integer> duplicates = numbers.stream()
                .filter(n -> Collections.frequency(numbers, n) > 1)
                .collect(Collectors.toSet());

        System.out.println(duplicates);
    }

    // 2. Find even numbers
    static void findEvenNumbers(List<Integer> numbers) {

        System.out.println("\n2. Even Numbers:");

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);
    }

    // 3. Find odd numbers
    static void findOddNumbers(List<Integer> numbers) {

        System.out.println("\n3. Odd Numbers:");

        numbers.stream()
                .filter(n -> n % 2 != 0)
                .forEach(System.out::println);
    }

    // 4. Find maximum number
    static void findMaximum(List<Integer> numbers) {

        System.out.println("\n4. Maximum Number:");

        int max = numbers.stream()
                .max(Integer::compareTo)
                .get();

        System.out.println(max);
    }

    // 5. Find minimum number
    static void findMinimum(List<Integer> numbers) {

        System.out.println("\n5. Minimum Number:");

        int min = numbers.stream()
                .min(Integer::compareTo)
                .get();

        System.out.println(min);
    }

    // 6. Sort numbers
    static void sortNumbers(List<Integer> numbers) {

        System.out.println("\n6. Sorted Numbers:");

        numbers.stream()
                .sorted()
                .forEach(System.out::println);
    }

    // 7. Remove duplicates
    static void removeDuplicates(List<Integer> numbers) {

        System.out.println("\n7. Remove Duplicates:");

        numbers.stream()
                .distinct()
                .forEach(System.out::println);
    }

    // 8. Count frequency
    static void countFrequency(List<Integer> numbers) {

        System.out.println("\n8. Frequency of Each Number:");

        Map<Integer, Long> frequency = numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(frequency);
    }

    // 9. Convert List to Map
    static void convertListToMap(List<Integer> numbers) {

        System.out.println("\n9. Convert List to Map:");

        Map<Integer, Integer> map = numbers.stream()
                .distinct()
                .collect(Collectors.toMap(
                        n -> n,
                        n -> n
                ));

        System.out.println(map);
    }

    // 10. Find second-highest number
    static void findSecondHighest(List<Integer> numbers) {

        System.out.println("\n10. Second Highest Number:");

        int secondHighest = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.out.println(secondHighest);
    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                10, 20, 30, 20, 40, 50, 10, 60, 30, 70
        );

        System.out.println("Original List:");
        System.out.println(numbers);

        findDuplicates(numbers);

        findEvenNumbers(numbers);

        findOddNumbers(numbers);

        findMaximum(numbers);

        findMinimum(numbers);

        sortNumbers(numbers);

        removeDuplicates(numbers);

        countFrequency(numbers);

        convertListToMap(numbers);

        findSecondHighest(numbers);
    }
}