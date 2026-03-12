package LeetCode;

public class BinaryStringOneSegment {
    public static void main(String[] args) {
        String s = "101";
        System.out.println(checkOnesSegment(s));
    }
    public static boolean checkOnesSegment(String s) {
        int oneCounter = 0;
        int counter =0;
        StringBuilder sb = new StringBuilder();
        while(s.contains(sb.append("1").toString()))
        {
            oneCounter++;
        }
        System.out.println(oneCounter);
        for(int i =0;i<s.length();i++)
        {
            if (Character.toString(s.charAt(i)).equals("1")) {
                counter++;
            }
        }
        return oneCounter == counter;
    }
}
