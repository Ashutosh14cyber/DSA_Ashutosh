package Array_medium;
/*Given an array of integers (positive and negative), rearrange the elements so that:

Positive and negative numbers appear alternately.

The relative order of positives and negatives should be maintained (if possible).

If one type of number runs out, append the remaining numbers at the end.

Example:
Input → [3, 1, -2, -5, 2, -4]  
Output → [3, -2, 1, -5, 2, -4]
*******************************************************
🔹 Step‑by‑Step Explanation
Separate the array into two lists:

positives → all positive numbers.

negatives → all negative numbers.

Merge them back alternately:

Take one positive, then one negative.

Continue until one list is exhausted.

Append the remaining elements of whichever list is longer.
*/
import java.util.*;

public class RearrangeBySign {
    public static int[] rearrange(int[] arr) {
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();

        // Step 1: Separate positives and negatives
        for (int num : arr) {
            if (num >= 0) positives.add(num);
            else negatives.add(num);
        }

        // Step 2: Merge alternately using for loop
        int[] result = new int[arr.length];
        int i = 0;

        for (; i < positives.size() && i < negatives.size(); i++) {
            result[2 * i] = positives.get(i);     // place positive at even index
            result[2 * i + 1] = negatives.get(i); // place negative at odd index
        }

        // Step 3: Append remaining positives
        for (int j = i; j < positives.size(); j++) {
            result[2 * j] = positives.get(j);
        }

        // Step 3: Append remaining negatives
        for (int j = i; j < negatives.size(); j++) {
            result[2 * j + 1] = negatives.get(j);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, -2, -5, 2, -4};
        int[] result = rearrange(arr);
        System.out.println(Arrays.toString(result));
        // Output: [3, -2, 1, -5, 2, -4]
    }
}
/*
 * **************************************************
 * DRY RUN:::
 * Array = [3, 1, -2, -5, 2, -4]

Positives = [3, 1, 2]

Negatives = [-2, -5, -4]

First loop:

result[0] = 3, result[1] = -2

result[2] = 1, result[3] = -5

result[4] = 2, result[5] = -4

No leftovers.
👉 Final result = [3, -2, 1, -5, 2, -4]
 * */

//Simpler Version:but dont prefer this:
//**********************************************************************
/*import java.util.Arrays;

public class RearrangeBySignSimple {
    public static void main(String[] args) {
        int[] arr = {3, 1, -2, -5, 2, -4};
        int n = arr.length;

        int[] result = new int[n];
        int posIndex = 0, negIndex = 0;

        // Step 1: find first positive and negative positions
        for (int i = 0; i < n; i++) {
            if (arr[i] >= 0) {
                result[posIndex * 2] = arr[i]; // place positives at even indices
                posIndex++;
            } else {
                result[negIndex * 2 + 1] = arr[i]; // place negatives at odd indices
                negIndex++;
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
*/