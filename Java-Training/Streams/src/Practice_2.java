import java.util.*;
import java.util.stream.Collectors;

public class Practice_2 {
    public static void main(String[] args) {

        // Phase-1
        List<Integer> numbers = Arrays.asList(
                10, 20, 10, 30, 40, 20, 50, 10, 60, 30, 70, 80
        );

        //	Find numbers greater than 30
        numbers.stream().filter(num-> num>30).forEach(System.out::println);

        //	Find squares of all numbers
        numbers.stream().map(num-> num*num).forEach(System.out::println);

        //	Remove duplicate numbers
        numbers.stream().distinct().forEach(System.out::println);

        //	Sort numbers in ascending order
        numbers.stream().sorted().forEach(System.out::println);

        //	Sort numbers in descending order
        numbers.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);

        //	Count numbers greater than 30
        long count = numbers.stream().filter(num-> {
            return num>30;
        }).count();
        System.out.println("Count of Numbers Greater The 30 :"+count);

        //	Find the sum of all numbers
        int sum =  numbers.stream().mapToInt(num-> num.intValue()).sum();
        System.out.println("Total Sum: "+sum);

        //	Find the average of all numbers
        double avg=numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("Average: "+avg);

        //	Find maximum and minimum numbers
        numbers.stream().mapToInt(Integer::intValue).max().ifPresent(System.out::println);
        numbers.stream().mapToInt(Integer::intValue).min().ifPresent(System.out::println);

        //	Find the top 3 highest numbers
        numbers.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);


        //Phase -2
        List<String> products = Arrays.asList(
                "Mobile", "Laptop", "Mobile",
                "Tablet", "Laptop", "Mobile",
                "Watch", "Tablet", "Laptop",
                "Mobile", "Watch"
        );

        //	Count the frequency of each product
        Map<String,Long> frequency =  products.stream().collect(Collectors.groupingBy(pro-> pro,Collectors.counting()));
        System.out.println("Frequencies: ");
        frequency.entrySet().stream().forEach(entry-> System.out.println(entry.getKey()+"->"+entry.getValue()));

        //	Find products purchased more than twice

        System.out.println("Product Purchased More Than Twice: ");
        frequency.entrySet().stream().filter(entry-> entry.getValue()>2).forEach(System.out::println);

        //	Find the most frequently occurring product
        System.out.println("Find the most frequently occurring product");
        frequency.entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed()).limit(1).forEach(System.out::println);

        //	Find the second most frequently occurring product
        System.out.println("\tFind the second most frequently occurring product");
        long secondHighestFrequency = frequency.values()
                .stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0L);
        frequency.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == secondHighestFrequency)
                .forEach(System.out::println);

        //	Find products occurring exactly twice
        System.out.println("Find products occurring exactly twice");
        frequency.entrySet().stream().filter(entry-> entry.getValue()==2).forEach(System.out::println);

        //	Find duplicate products
        System.out.println("Find Duplicate Products");
        frequency.entrySet().stream().filter(entry-> entry.getValue()>1).forEach(System.out::println);

        //	Sort products alphabetically
        System.out.println("\tSort products alphabetically");
        products.stream().sorted().forEach(System.out::println);

        //	Get the top 2 frequently occurring products
        System.out.println("\tGet the top 2 frequently occurring products");
        frequency.entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed()).limit(2).forEach(System.out::println);







    }
}
