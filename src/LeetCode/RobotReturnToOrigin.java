package LeetCode;

public class RobotReturnToOrigin {
    public static void main(String[] args) {
        String moves = "LL";
        System.out.println(judgeCircle(moves));
    }
    public static boolean judgeCircle(String moves) {
        char[] ch = moves.toCharArray();
        int countU =0;
        int countD =0;
        int countL =0;
        int countR =0;
        for(Character c : ch)
        {
            if(c == 'U')
            {
                countU++;
            }
            else if (c == 'D')
            {
                countD++;
            }
            else if (c == 'L')
            {
                countL++;
            }
            else if (c == 'R')
            {
                countR++;
            }
        }
//        System.out.println("UP : "+countU+", Down: "+countD+", Left: "+countL+", Right: "+countR);
        return (countU == countD && countL == countR);
    }
}
