package LeetCode;

public class ReversePrefixWord {
    public static void main(String[] args) {
        String word = "abcd";
        char ch = 'z';
        System.out.println(reversePrefix(word,ch));
    }
    public static String reversePrefix(String word, char ch) {
        StringBuilder sb = new StringBuilder();
        if(!word.contains(Character.toString(ch)))
        {
            sb.append(word);
        }
        else
        {
            for(int i=0;i<word.length();i++)
            {
                if(i<=word.indexOf(ch))
                {
                    sb.append(word.charAt(i));
                    if(i==word.indexOf(ch))
                    {
                        sb.reverse();
                    }
                }
                else{
                    sb.append(word.charAt(i));
                }
            }
        }
        return sb.toString();
    }
}
