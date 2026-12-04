package Week_5;

import java.util.Scanner;

public class Container_maxWater {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] height = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        System.out.println("Maximum water: " + maxWater(height));
    }


    public static int maxWater(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while(left  < right){
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);// Math.min() will check which is less and then assign it to minHeight

            int area = width * minHeight;

            maxWater = Math.max(maxWater, area);// Math.max() will check whose value is more and then it will assign it to maxWater

            if(height[left] < height[right]){
                left++;
            }
            else {
                right--;
            }
        }
        return maxWater;
    }
}
//Time Complexity : O(n)
//Space Complexity : O(1)