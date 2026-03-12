package LeetCode;

public class ValidPalindrome2 {
    public static void main(String[] args) {
        String s = "abccbda";
        System.out.println(validPalindrome(s));
    }

    private static boolean validPalindrome(String s) {
        int i=0;
        int j = s.length()-1;
        while(i<=j)
        {
            if(s.charAt(i)==s.charAt(j))
            {
                i++;
                j--;
            }
            else{
                return isPalindrome(s,i+1,j) || isPalindrome(s,i,j-1);
            }
        }
        return true;
    }
    public static boolean isPalindrome(String s,int i,int j)
    {
        while(i<=j)
        {
            if(s.charAt(i) == s.charAt(j))
            {
                i++;
                j--;
            }
            else {
                return false;
            }
        }
        return true;
    }

    /*public static boolean BruteForceTooLongToEvaluate(String s) {
        StringBuilder sb = new StringBuilder(s);
        String str = sb.reverse().toString();
        if(s.equals(str))
        {
            return true;
        }

        for(int i=0;i<s.length();i++)
        {
            StringBuilder sb1 = new StringBuilder(s);
            String newString = sb1.deleteCharAt(i).toString();
            StringBuilder sb2 = new StringBuilder(newString);
            String reverse = sb2.reverse().toString();
            if(newString.equals(reverse))
            {
                return true;
            }
        }
        return false;
    }*/
}


