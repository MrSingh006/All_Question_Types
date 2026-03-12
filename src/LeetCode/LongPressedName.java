package LeetCode;

public class LongPressedName {
    public static void main(String[] args) {
        String name = "a";
        String typed = "b";
        System.out.println(isLongPressedName(name, typed));
    }
    public static boolean isLongPressedName(String name, String typed) {
        if(name.charAt(0) != typed.charAt(0))
        {
            return false;
        }
        int i=1,j =1;
        while(i<name.length() && j<typed.length())
        {
            if(name.charAt(i) == typed.charAt(j))
            {
                i++;
                j++;
            }
            else
            {
                if(typed.charAt(j) == typed.charAt(j-1))
                {
                    j++;
                }
                else
                {
                    return false;
                }
            }
        }
        //Case 1 : i and j both reached end of the String
        if(i == name.length() && j == typed.length())
            return true;

            //Case 2 : First word is not yet complete traversed. The second word is complete
        else if(i != name.length() && j == typed.length())
            return false;

            //Case 3: First word complete. The second word still has some characters left.
        else{
            while(j != typed.length()){
                if(typed.charAt(j) == typed.charAt(j-1))
                    j++;

                else
                    return false;
            }
        }
        return true;
    }

    /*public static boolean BruteForceNoSolution(String name, String typed) {
        if(name.length()>typed.length())
        {
            return false;
        }
        Map<Character,Integer> nameMap = new HashMap<>();
        char[] ch = name.toCharArray();
        for(char c : ch)
        {
            if(nameMap.containsKey(c))
            {
                nameMap.put(c,nameMap.get(c)+1);
            }
            else{
                nameMap.put(c,1);
            }
        }
        // System.out.println(nameMap);
        Map<Character,Integer> typedMap = new HashMap<>();
        char[] ch1 = typed.toCharArray();
        for(char c : ch1)
        {
            if(typedMap.containsKey(c))
            {
                typedMap.put(c,typedMap.get(c)+1);
            }
            else{
                typedMap.put(c,1);
            }
        }
        // System.out.println(typedMap);
        for(char c : ch)
        {
            if(nameMap.containsKey(c) && typedMap.containsKey(c))
            {
                // logic
                if(nameMap.get(c)>typedMap.get(c))
                {
                    return false;
                }
                else if(name.length()==typed.length() && name.indexOf(c) == typed.indexOf(c))
                {
                    return true;
                }
                else if(name.length()==typed.length() && name.indexOf(c) != typed.indexOf(c))
                {
                    return false;
                }
            }
            else {
                return false;
            }
        }

        return true;
    }
*/
}
