package LeetCode;

public class ValidPalindrome {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(s));
    }
    public static boolean isPalindrome(String s) {
        String str = s.toLowerCase();
        String word = str.replaceAll("[^a-z0-9]","");
        StringBuilder sb = new StringBuilder(word);
        return sb.reverse().toString().equals(word);
    }
}
