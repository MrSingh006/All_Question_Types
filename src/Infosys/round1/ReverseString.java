import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        String str= "Paurav";
        reverseString(str);
//        usingStream(str);
    }

//    private static void usingStream(String str) {
//        char[] arr = str.toCharArray();
//        Arrays.stream(arr).map();
//    }

    private static void reverseString(String str) {
        char[] arr = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(int i =arr.length-1;i>=0;i--)
        {
            sb.append(arr[i]);
        }
        System.out.println(sb);
    }
}
