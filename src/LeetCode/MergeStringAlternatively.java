package LeetCode;

public class MergeStringAlternatively {
    public static void main(String[] args) {
        String word1 = "ab";
        String word2 = "pqrs";
        System.out.println(mergeAlternately(word1, word2));
        System.out.println(easySolution(word1, word2));
    }

    public static String easySolution(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < word1.length() || i<word2.length())
        {
            if (i < word1.length())
            {
                sb.append(word1.charAt(i));
            }
            if (i < word2.length())
            {
                sb.append(word2.charAt(i));
            }
            i++;
        }
        return sb.toString();
    }

    public static String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int j = 0;
        if (word1.length() >= word2.length()) {
            while (i < word1.length()) {
                if (i < word1.length()) {
                    sb.append(word1.charAt(i));
                    i++;
                }
                if (j < word2.length()) {
                    sb.append(word2.charAt(j));
                    j++;
                }
            }
        } else {
            while (j < word2.length()) {
                if (i < word1.length()) {
                    sb.append(word1.charAt(i));
                    i++;
                }
                if (j < word2.length()) {
                    sb.append(word2.charAt(j));
                    j++;
                }
            }

        }
        return sb.toString();
    }
}
