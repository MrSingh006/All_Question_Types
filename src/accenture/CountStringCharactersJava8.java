package accenture;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountStringCharactersJava8 {

    public static void main(String[] args) {
        String s = "Paurav";
        characterCount(s);
    }

    private static void characterCount(String s) {
        Map<Character, Long> collect = s.chars() // it converts "String" into an "IntStream" of character codes.
                .mapToObj(c -> (char) c) // converting from "IntStream" to character
                .filter(c -> !Character.isWhitespace(c)) // remove whitespaces if present
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));


        collect.forEach((character,count)-> System.out.println(character+":"+count));

    }
}
