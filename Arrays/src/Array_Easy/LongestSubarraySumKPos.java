package Array_Easy;
/*Given an array of positive integers and a target sum k, find the length of the longest subarray whose sum equals k
 * 
 * Key Idea (Sliding Window)
Since all numbers are positive, the subarray sum will only increase when we move the right pointer forward.

If the sum becomes greater than k, we shrink the window from the left.

If the sum equals k, update the maximum length.

👉 Time Complexity: 
𝑂(𝑛), Space Complexity: 𝑂(1).


🔹 What is Sliding Window?
It’s a technique used to solve problems on arrays or strings.

Instead of checking every possible subarray (which is slow), we maintain a window (a range of indices) that slides across the array.

The window can expand (move right) or shrink (move left) depending on the condition.

👉 Think of it like a magnifying glass moving across the array, focusing only on a portion at a time.*/

public class LongestSubarraySumKPos {//only Positive nos
    public static int longestSubarray(int[] arr, int k) {
        int left = 0, right = 0;
        int sum = 0, maxLen = 0;

        while (right < arr.length) {
            sum += arr[right];

            // Shrink window if sum > k
            while (sum > k) {
                sum -= arr[left];
                left++;
            }
            

            // Check if sum == k
            if (sum == k) {
                maxLen = Math.max(maxLen, right - left + 1);/*right - left + 1

This calculates the current window length.

Why +1? Because if left = 2 and right = 4, the window covers indices [2,3,4] → length = 3.

Formula: length = (endIndex - startIndex + 1).*/
            }

            right++;
        }
        return maxLen;
    }
/*DRY RUNNN...
 * Array = [1, 2, 1, 1, 1, 3, 2]  
Target sum k = 5
left = 0 (start of window)

right = 0 (end of window)

sum = 0 (current window sum)

maxLen = 0 (answer we’re tracking)

Step-by-Step Execution
Start

Add arr[0] = 1 → sum = 1

Window = [1]

sum < k → continue

maxLen = 0

Expand right = 1

Add arr[1] = 2 → sum = 3

Window = [1,2]

sum < k → continue

maxLen = 0

Expand right = 2

Add arr[2] = 1 → sum = 4

Window = [1,2,1]

sum < k → continue

maxLen = 0

Expand right = 3

Add arr[3] = 1 → sum = 5

Window = [1,2,1,1]

sum == k → update maxLen = 4

Expand right = 4

Add arr[4] = 1 → sum = 6

Window = [1,2,1,1,1]

sum > k → shrink from left:

Remove 1 → sum = 5 → Window = [2,1,1,1]

sum == k → update maxLen = 4

Expand right = 5

Add arr[5] = 3 → sum = 8

Window = [2,1,1,1,3]

sum > k → shrink step by step:

Remove 2 → sum = 6 → Window = [1,1,1,3]

Remove 1 → sum = 5 → Window = [1,1,3]

sum == k → length = 3 → maxLen stays 4

Expand right = 6

Add arr[6] = 2 → sum = 7

Window = [1,1,3,2]

sum > k → shrink step by step:

Remove 1 → sum = 6 → Window = [1,3,2]

Remove 1 → sum = 5 → Window = [3,2]

sum == k → length = 2 → maxLen stays 4

Longest subarray length = 4

*/
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 1, 1, 3, 2};
        int k = 5;
        System.out.println(longestSubarray(arr, k)); // Output: 4
    }
}
