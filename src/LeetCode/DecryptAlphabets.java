package LeetCode;

import java.util.HashMap;
import java.util.Map;

public class DecryptAlphabets {
    public static void main(String[] args) {
        String s = "10#11#12";
        System.out.println(freqAlphabets(s));
    }
    public static String freqAlphabets(String s) {
        Map<String,Character> map = new HashMap<>();
        int k =1;
        for(char ch = 'a';ch<='z';ch++)
        {
            if(k<10)
            {
                map.put(String.valueOf(k),ch);
            }
            else {
                map.put(String.valueOf(k)+"#",ch);
            }
            k++;
        }
//        System.out.println(map);
        StringBuilder sb = new StringBuilder();
        int i = s.length()-1;
        while(i>=0)
        {
            if(s.charAt(i)=='#')
            {
                sb.append(map.get(s.substring(i-2,i+1)));
                i-=3;
            }
            else {
                sb.append(map.get(s.substring(i ,i+1)));
                i--;
            }
        }
        return sb.reverse().toString();
    }
}
