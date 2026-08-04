package Array_medium;
/*Kadane’s original algorithm only gives the maximum sum, not the actual subarray.
To track the subarray, we need extra indices:

tempStart → marks where a new subarray might begin.

start → the beginning index of the best subarray found so far.

end → the ending index of the best subarray found so far.

Step‑by‑Step Logic
At each index i, decide:

If arr[i] > currentSum + arr[i],
→ start a new subarray at i (tempStart = i).

Else, extend the current subarray (currentSum += arr[i]).

If currentSum > maxSum,
→ update maxSum, and set start = tempStart, end = i.

At the end, the subarray is arr[start...end].*/
import java.util.Arrays;

public class KadaneTrackSubarray {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int currentSum = arr[0];
        int maxSum = arr[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < arr.length; i++) {
            // Decide: start new subarray or extend
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                tempStart = i;//new subarray starts here
            } else {
                currentSum += arr[i];//extend part 
            }

            // Update maxSum and indices
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        System.out.println("Maximum Subarray Sum = " + maxSum);
        for (int i = start; i <= end; i++) {
            System.out.print("Subarray with max sum:-"+arr[i] + " ");
        }
//or this one new short type ...
        //System.out.println("Subarray = " + Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
    }
}
/*Find the maximum subarray sum and also print the subarray that gives this sum.

Array = [-2, 1, -3, 4, -1, 2, 1, -5, 4]

 
 Variables Used
currentSum → sum ending at current index

maxSum → best sum overall

tempStart → potential start index of a new subarray

start, end → indices of the best subarray

Step‑by‑Step Dry Run
Start with currentSum = -2, maxSum = -2.

At index 1 (1): starting fresh at 1 is better than extending -2 + 1. So currentSum = 1, update maxSum = 1.

At index 2 (-3): extending gives 1 + (-3) = -2. That’s worse, so currentSum = -2. maxSum stays 1.

At index 3 (4): starting fresh at 4 is better than -2 + 4. So currentSum = 4, update maxSum = 4.

At index 4 (-1): extend → 4 + (-1) = 3. currentSum = 3, maxSum still 4.

At index 5 (2): extend → 3 + 2 = 5. currentSum = 5, update maxSum = 5.

At index 6 (1): extend → 5 + 1 = 6. currentSum = 6, update maxSum = 6.

At index 7 (-5): extend → 6 + (-5) = 1. currentSum = 1, maxSum stays 6.

At index 8 (4): extend → 1 + 4 = 5. currentSum = 5, maxSum stays 6.
 
 
 Tracking the Subarray
When we reset at index 3 (4), we mark tempStart = 3.

As we extend through indices 4, 5, 6, the best subarray becomes [4, -1, 2, 1].

That’s the subarray giving the maximum sum 6.*/
