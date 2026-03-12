package LeetCode;

public class HalvesAreAlike {
    public static void main(String[] args) {
        String s = "BoOK";
        System.out.println(halvesAreAlike(s));
    }
    public static boolean halvesAreAlike(String s) {
        int count1 = 0;
        int count2 = 0;
        for(int i=0;i<s.length();i++)
        {
            if(i<s.length()/2)
            {
                if(s.toLowerCase().charAt(i) == 'a' || s.toLowerCase().charAt(i) == 'e' ||
                        s.toLowerCase().charAt(i) == 'i' || s.toLowerCase().charAt(i) == 'o' ||
                        s.toLowerCase().charAt(i) == 'u')
                {
                    count1++;
                }
            }
            else {
                if(s.toLowerCase().charAt(i) == 'a' || s.toLowerCase().charAt(i) == 'e' ||
                        s.toLowerCase().charAt(i) == 'i' || s.toLowerCase().charAt(i) == 'o' ||
                        s.toLowerCase().charAt(i) == 'u')
                {
                    count2++;
                }
            }
        }
        return count1 == count2;
    }
}
