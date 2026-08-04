package Array_Easy;
//Given a binary array (containing only 0s and 1s), find the maximum number of consecutive 1s.
/*Approach
Traverse the array.

Maintain a counter count for current consecutive 1s.

If you see a 1, increment count.

If you see a 0, reset count = 0.

Track the maximum value of count in a variable maxCount.
👉 Time Complexity: 
𝑂(𝑛), Space Complexity: 𝑂(1).*/

import java.util.*;

public class MaxConsecutiveOnes {
    // Method to find maximum consecutive ones
    public static int findMaxConsecutiveOnes(int[] arr) {
        int count = 0, maxCount = 0;
        for (int num : arr) {
            if (num == 1) {
                count++;
                maxCount = Math.max(maxCount, count);
            } else {
                count = 0; // reset when 0 found
            }
        }
        return maxCount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt(); // size of array
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt(); // user input
        }
        
        System.out.println("MAximum consecutive Ones:"+findMaxConsecutiveOnes(arr));
    }
}
