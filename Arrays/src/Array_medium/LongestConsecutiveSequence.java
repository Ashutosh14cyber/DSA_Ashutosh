package Array_medium;
/*Problem Statement
Given an unsorted array of integers, find the length of the longest consecutive elements sequence.
The sequence must consist of consecutive numbers (like 1,2,3,4).
The order inside the array doesn’t matter.

Example:
Input → [100, 4, 200, 1, 3, 2]  
Output → 4 (because the longest consecutive sequence is [1,2,3,4]).*/
import java.util.*;

public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int longest = 0;

        for (int num : set) {
            // Step 1: check if num is start of a sequence
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int count = 1;

                // Step 2: count consecutive numbers
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest Consecutive Sequence Length = " + longestConsecutive(arr));
        // Output: 4
    }
}
/*We want the length of the longest consecutive numbers sequence in an unsorted array.
Example: [100, 4, 200, 1, 3, 2] → longest sequence is [1, 2, 3, 4] → length = 4.

Step‑by‑Step Dry Run
Array = [100, 4, 200, 1, 3, 2]

Step 1: Put all numbers in a HashSet
Set = {100, 4, 200, 1, 3, 2}  
👉 This lets us check if a number exists in O(1).

Step 2: Check each number
We ask: “Is this number the start of a sequence?”  
That means: num - 1 should NOT be in the set.

Check 100:

99 not in set → start of sequence.

Sequence = [100] → length = 1.

Longest = 1.

Check 4:

3 is in set → not a start. Skip.

Check 200:

199 not in set → start of sequence.

Sequence = [200] → length = 1.

Longest = max(1,1) = 1.

Check 1:

0 not in set → start of sequence.

Sequence = [1, 2, 3, 4] → length = 4.

Longest = max(1,4) = 4.

Check 3:

2 is in set → not a start. Skip.

Check 2:

1 is in set → not a start. Skip.

Step 3: Final Answer
Longest consecutive sequence length = 4  
Sequence = [1, 2, 3, 4]
*/
