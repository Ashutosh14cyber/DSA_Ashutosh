package Array_Easy;
/*Here Why Sliding Window Fails with Negatives
With negatives, the sum can decrease when expanding right.

That breaks the sliding window logic (because shrinking left no longer guarantees correctness).

So we use Prefix Sum + HashMap:
Maintain a running sum (prefixSum).

If prefixSum == k, then subarray from start to current index has sum k.

If (prefixSum - k) exists in the map, then there’s a subarray ending at current index with sum k.

Store the earliest index of each prefix sum in the map (to maximize length).

👉 Time Complexity: 
𝑂(𝑛), Space: 𝑂(𝑛).
*/

/*Concept of PrefixSum:
 * Step-by-Step Example (k = 3)
Array = [1, -1, 5, -2, 3]

At i=0 → prefixSum=1 → not equal to k.

At i=1 → prefixSum=0 → not equal to k.

At i=2 → prefixSum=5 → check (5-3=2) in map? No.

At i=3 → prefixSum=3 → equals k → subarray [1,-1,5,-2] length=4.

At i=4 → prefixSum=6 → check (6-3=3) in map? Yes, at index 3 → subarray [3] length=1.

👉 Longest length = 4*/

import java.util.*;

public class LongestSubarraySumK {
    public static int longestSubarray(int[] arr, int k) {
        Map<Integer, Integer> prefixMap = new HashMap<>();
        int sum = 0, maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == k) {
                maxLen = i + 1;//at i=3 we got it so position is i+1...
            }

            if (prefixMap.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - prefixMap.get(sum - k));/*i - prefixMap.get(sum - k)
prefixMap.get(sum - k) gives the earliest index where (sum - k) was seen.

Subarray length = current index i minus that earlier index.

Example:

Current index i = 4, sum = 6, k = 3.

(sum - k = 3) exists in map at index 3.

Subarray length = 4 - 3 = 1 → subarray [3].*/
            }

            prefixMap.putIfAbsent(sum, i);
        }
        return maxLen;
    }
    /*🔹 Step-by-Step Example (k = 3)
Array = [1, -1, 5, -2, 3]

At i=0 → prefixSum=1 → not equal to k.

At i=1 → prefixSum=0 → not equal to k.

At i=2 → prefixSum=5 → check (5-3=2) in map? No.

At i=3 → prefixSum=3 → equals k → subarray [1,-1,5,-2] length=4.

At i=4 → prefixSum=6 → check (6-3=3) in map? Yes, at index 3 → subarray [3] length=1.

👉 Longest length = 4.



 if (prefixMap.containsKey(sum - k)) {
               
            }......This Part below...

Array = [1, -1, 5, -2, 3], k = 3

Let’s dry run:

At i=3 → prefix sum = 3

Check (sum - k = 3 - 3 = 0)

Is 0 in map? Yes, at index 1.

That means subarray from index 2 to 3 ([5, -2]) has sum = 3.

At i=4 → prefix sum = 6

Check (sum - k = 6 - 3 = 3)

Is 3 in map? Yes, at index 3.

That means subarray from index 4 to 4 ([3]) has sum = 3.

 ### THIS PART>...maxLen = Math.max(maxLen, i - prefixMap.get(sum - k));
 i - prefixMap.get(sum - k)
prefixMap.get(sum - k) gives the earliest index where (sum - k) was seen.

Subarray length = current index i minus that earlier index.

Example:

Current index i = 4, sum = 6, k = 3.

(sum - k = 3) exists in map at index 3.

Subarray length = 4 - 3 = 1 → subarray [3].
 
 */

    public static void main(String[] args) {
        int[] arr = {1, -1, 5, -2, 3};
        int k = 3;
        System.out.println(longestSubarray(arr, k)); // Output: 4
    }
}
