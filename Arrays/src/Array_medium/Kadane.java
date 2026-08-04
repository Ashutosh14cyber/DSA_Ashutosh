package Array_medium;
/*🎯 Problemi=1 arr[i]=1 currentSum=1 maxSum=1
i=2 arr[i]=-3 currentSum=-2 maxSum=1
i=3 arr[i]=4 currentSum=4 maxSum=4
i=4 arr[i]=-1 currentSum=3 maxSum=4
i=5 arr[i]=2 currentSum=5 maxSum=5
i=6 arr[i]=1 currentSum=6 maxSum=6
i=7 arr[i]=-5 currentSum=1 maxSum=6
i=8 arr[i]=4 currentSum=5 maxSum=6
Final Maximum Subarray Sum = 6

Find the maximum subarray sum in a given array (contiguous elements).
*********************************************************************
Kadane’s Algorithm Idea
Keep track of two variables:

currentSum → maximum sum ending at current index.

maxSum → overall maximum sum found so far.

At each step:

Add the current element to currentSum.

If currentSum becomes smaller than the current element itself, reset currentSum to that element (start a new subarray).

Update maxSum if currentSum is larger.

👉 Time Complexity: O(n), Space: O(1).

*/
public class Kadane {
    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {//note here i is starting from 1 and 
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(arr)); // Output: 6
    }
}
/*/[-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * i=1 arr[i]=1 currentSum=1 maxSum=1
i=2 arr[i]=-3 currentSum=-2 maxSum=1
i=3 arr[i]=4 currentSum=4 maxSum=4
i=4 arr[i]=-1 currentSum=3 maxSum=4
i=5 arr[i]=2 currentSum=5 maxSum=5
i=6 arr[i]=1 currentSum=6 maxSum=6
i=7 arr[i]=-5 currentSum=1 maxSum=6
i=8 arr[i]=4 currentSum=5 maxSum=6
Final Maximum Subarray Sum = 6
*/

		
		
