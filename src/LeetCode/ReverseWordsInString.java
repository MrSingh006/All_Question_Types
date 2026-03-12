package LeetCode;

import java.util.Arrays;

public class ReverseWordsInString {
    public static void main(String[] args) {
        String s = "Mr Ding";
        System.out.println(reverseWords(s));
    }
    public static String reverseWords(String s) {
        String[] str = s.split(" ");
        StringBuilder sb1 = new StringBuilder();
        for(String st : str)
        {
            StringBuilder sb = new StringBuilder();
            sb.append(st).reverse();
            sb1.append(sb+" ");
        }
        return sb1.toString().trim();
    }
}
