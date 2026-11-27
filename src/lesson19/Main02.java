package lesson19;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Main02 {
    public static void main(String[] args) {
        Random rand = new Random();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            list.add(rand.nextInt(-10, 11));
        }
        System.out.println(list);
        //System.out.println(list.stream().distinct().toList());

        List<String> list1 = list.stream()
                .filter(elem -> elem > 0)
                .peek(elem -> System.out.print(elem + " "))
                .map("A"::repeat)
                .toList();
        //System.out.println("\n" + list1);

        System.out.println("\n" + list.stream().filter(elem -> elem > 0)
                .max(Integer::compareTo)
                .orElseThrow());

        //System.out.println("\n" + list.stream().filter(elem -> elem > 0)
        //                .limit(0).findAny()
        //        .orElseThrow(() -> new IllegalArgumentException("no value dummy")));

        System.out.println(list.stream().reduce(0, (sum, elem) -> sum + elem));
        System.out.println(list.stream().allMatch(elem -> elem < 20));
        System.out.println(list.stream().allMatch(elem -> elem > 0));
        System.out.println(list.stream().anyMatch(elem -> elem > 0));
        System.out.println(list.stream().noneMatch(elem -> elem > 20));



    }
}
