package LeetCode;

public class MaxRepeatingSubstring {
    public static void main(String[] args) {
        String sequence = "aaabaaaabaaabaaaabaaaabaaaabaaaaba";
//        String sequence = "aaabaaaab aaaba aaaba aaaba aaaba aaaba";
        String word = "aaaba";
        System.out.println(maxRepeating(sequence, word));
    }
    public static int maxRepeating(String sequence, String word) {
        int res = 0;
        StringBuilder sb = new StringBuilder();
        while(sequence.contains(sb.append(word).toString())){
            res++;
        }
        return res;
    }
}
