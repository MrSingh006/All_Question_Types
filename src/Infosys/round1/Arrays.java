import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Arrays {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ava", "Alberto", "Sarah", "Sam", "Smith");
        names = names.stream().filter(s -> s.startsWith("S")).collect(Collectors.toList());
        for (String name : names) {
            System.out.println("Names Start with S: " + name);
        }
    }


    }
}
