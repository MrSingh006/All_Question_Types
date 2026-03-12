import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class ListInteger {
    public static void main(String[] args) {
        ArrayList<Integer> iList = new ArrayList<>();
        iList.add(10);
        iList.add(40);
        iList.add(36);
        iList.add(15);
        iList.add(5);
        printSequence(iList);
    }

    private static void printSequence(ArrayList<Integer> iList)
    {
//        ArrayList<Integer> arr =
        iList.stream().filter(i->i>=36).forEach(System.out::println);

    }
}
