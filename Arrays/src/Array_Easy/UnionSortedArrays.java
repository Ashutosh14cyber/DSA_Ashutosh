package Array_Easy;

import java.util.*;

public class UnionSortedArrays {
    public static List<Integer> union(int[] arr1, int[] arr2) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                result.add(arr1[i]);
                i++;
            } else if (arr2[j] < arr1[i]) {
                result.add(arr2[j]);
                j++;
            } else { // equal
                result.add(arr1[i]);
                i++;
                j++;
            }
        }

        // Add remaining elements
        while (i < arr1.length) result.add(arr1[i++]);
        while (j < arr2.length) result.add(arr2[j++]);

        // Remove duplicates (since arrays are sorted, just check neighbors)
        List<Integer> finalResult = new ArrayList<>();
        for (int x : result) {
            if (finalResult.isEmpty() || finalResult.get(finalResult.size()-1) != x)/*finalResult.get(finalResult.size()-1) != x → Check the last element added.

If the last element is different from x, add x.

If it’s the same, skip (this avoids duplicates).*/
                finalResult.add(x);
        }
        return finalResult;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 4, 5};
        int[] arr2 = {2, 3, 5, 6};
        System.out.println("Union: " + union(arr1, arr2));
    }
}
