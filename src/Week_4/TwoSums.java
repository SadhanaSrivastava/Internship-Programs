package Week_4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSums {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size : ");
        int n = sc.nextInt();
        int[] num = new int[n];

        System.out.println("Enter the elements : ");

        for (int i = 0; i < num.length; i++) {
            num[i] = sc.nextInt();
        }
        System.out.println("Enter the Target : ");
        int target = sc.nextInt();

        int[] result = twoSums(num , target);
        System.out.println(Arrays.toString(result));
    }


    public static int[] twoSums(int[] nums, int target){
        int[] ans = new int[2];
        ans[0] = ans[1] = -1;

        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int n = nums[i];
            int needed = target - n;

            if(map.containsKey(needed)){
                ans[0] = map.get(needed);
                ans[1] = i;
            }
            map.put(n , i);
        }
        return ans;
    }
}
