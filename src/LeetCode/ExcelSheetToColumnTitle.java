package LeetCode;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;

public class ExcelSheetToColumnTitle {
    public static void main(String[] args) {
        int columnNumber = 1;
        System.out.println(convertToTitle(columnNumber));
    }
    public static String convertToTitle(int columnNumber) {
        int totalLength = 2^31-1;
        StringBuilder sb = new StringBuilder();
        Map<Integer,String> map = new HashMap<>();
        int k =1;
        Character ch = 'A';
        String s = "";
        while(k<150)
        {
            if(k<=26)
            {
                map.put(k,ch.toString());
                ch++;
            }
            else {
                // s += map.get(k%26);
                map.put(k,s += ch.toString());
            }
            if(k%26 == 0)
            {
                ch = 'A';
            }
            k++;
        }
        System.out.println(map);
        return null;
    }
}
