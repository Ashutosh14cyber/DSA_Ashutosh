package Array_medium;
/*🎯 Problem
Given an array containing only 0s, 1s, and 2s, sort it in ascending order without using extra space and in O(n) time.
Approaches
1. Counting Sort (Simple but 2 passes)
Count number of 0s, 1s, and 2s.

Rewrite the array accordingly.
👉 Time: O(n), Space: O(1).

2. Dutch National Flag Algorithm (Optimal, 1 pass)
Use three pointers:

low → boundary for 0s

mid → current element

high → boundary for 2s

Logic

If arr[mid] == 0 → swap with arr[low], move both forward.

If arr[mid] == 1 → just move mid forward.

If arr[mid] == 2 → swap with arr[high], move high backward.


Swap rules:

If 0 → move to front (low).

If 1 → leave in middle.

If 2 → move to end (high).


👉 Time: O(n), Space: O(1).
*/
public class Sort012 {
    public static void sortColors(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else { // arr[mid] == 2
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {2, 0, 2, 1, 1, 0};
        sortColors(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
        // Output: 0 0 1 1 2 2
    }
}
/**/