package LeetCode;

import java.util.Arrays;

public class DefuseBomb {
    public static void main(String[] args) {
        int[] code = {2, 4, 9, 3};
        int k = -2;
        System.out.println(Arrays.toString(decrypt(code, k)));
    }

    public static int[] decrypt(int[] code, int k) {
        int[] arr = new int[code.length];

        if (k > 0) {
            for (int i = 0; i < code.length; i++) {
                int ans = 0;
                for (int j = i + 1; j <= k + i; j++) {
                    ans += code[j % code.length];
                }
                System.out.println(ans);
                arr[i] = ans;
            }
        }
        else if (k < 0)
        {
            for(int i =code.length-1;i>=0;i--)
            {
                int ans =0;
                for (int j = i-1 ; j >k+i-1; j--)
                {
                    if(j>=0)
                    {
                        ans+=code[j];
                    }
                    else{
                        ans+=code[code.length + j];
                    }
                }
                System.out.println(ans);
                arr[i] = ans;
            }
        }
        else
        {
            return new int[code.length];
        }
        return arr;
    }
}
