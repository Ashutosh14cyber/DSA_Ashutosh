package Array_medium;
/*You are given:

An array of integers arr[]

A target sum k

Find two numbers in the array that add up to k.
Return their indices (or say they exist).


Approaches::-
1. Brute Force (O(n²))
Check every pair (i, j) → see if arr[i] + arr[j] == k.

Simple but slow.

2. Optimal (HashMap) (O(n))
Use a map to store numbers we’ve seen.

For each element x, check if (k - x) is already in the map.

If yes → we found the pair.

If not → store x in the map for future.*/
import java.util.*;

public class TwoSum {
    public static int[] twoSum(int[] arr, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = k - arr[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(arr[i], i);
        }
        return new int[]{-1, -1}; // if no pair found
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int k = 9;
        int[] result = twoSum(arr, k);
        System.out.println(result[0] + " " + result[1]); // Output: 0 1
    }
}

