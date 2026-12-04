package Week_5;

import java.util.Arrays;
import java.util.Scanner;

public class MergeTwo_SortedArray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of first array :");
        int m = sc.nextInt();

        System.out.println("Enter size of second array :");
        int n = sc.nextInt();

        int[] nums1 = new int[m + n];
        int[] nums2 = new int[n];

        System.out.println("Enter first array elements in sorted order :");
        for (int i = 0; i < m; i++) {
            nums1[i] = sc.nextInt();
        }

        System.out.println("Enter second array elements in sorted order :");
        for (int i = 0; i < n; i++) {
            nums2[i] = sc.nextInt();
        }

        merge(nums1, m, nums2, n);

        System.out.println("Merged sorted array :");
        System.out.println(Arrays.toString(nums1));

        sc.close();
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n){

        int i = m - 1;
        int j = n - 1;
        int k = m  + n - 1;

        while(i >= 0 && j >= 0){

            if(nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
            }
            else {
                nums1[k] = nums2[j];
                j--;
            }

            k--;
        }

        while(j >= 0){
            nums1[k] = nums2[j];
            j--;
            k--;

        }
    }

}
//Time Complexity : O(m + n)
//Space Complexity : O(1)