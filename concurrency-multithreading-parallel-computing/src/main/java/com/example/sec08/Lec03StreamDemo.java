package com.example.sec08;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Lec03StreamDemo {

    static void main() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Being and Time", "Heidegger", 560, Type.PHILOSOPHY));
        books.add(new Book("The Trial", "Franz Kafka", 240, Type.NOVEL));
        books.add(new Book("Death on The Nile", "Agatha Christie", 370, Type.THRILLER));
        books.add(new Book("Ancient Greece", "Robert F.", 435, Type.HISTORY));
        books.add(new Book("Ancient Rome", "Robert F.", 860, Type.HISTORY));
        books.add(new Book("Death of Virgil", "Hermann Broch", 590, Type.NOVEL));
        books.add(new Book("The Stranger", "Albert Camus", 560, Type.NOVEL));

        // map() and flatMap() are similar to selecting a column in SQL
        // transform the original values
        // number of characters in every word
        List<String> words = Arrays.asList("Adam", "Ana", "Daniel");

        // create a list containing the squared values
        List<Integer> nums = Arrays.asList(1, 2, 3, 4);

        nums.stream().map(x -> x * x)
                .toList()
                .forEach(System.out::println);

        System.out.println("-----------------------------");
        // flatMap() - mapping each array not with a stream but with the
        // contents of that stream
        // [[1, 3, 5], [5, 13]] -> [1, 3, 5, 5, 13]
        // "hello" "shell" - get all the unique characters (h,e,l,o,s)
        String[] array = {"hello", "shell"};

        Arrays.stream(array)
                .map(s -> s.split(""))
                .flatMap(Arrays::stream)
                .distinct()
                .forEach(System.out::println);
    }
}
