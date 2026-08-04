package Array_Easy;

import java.util.*;
/*CONCEPT and dry run
 * arr = [0, 1, 0, 3, 12]
 * Step 1: Initialize
j = 0 → position where the next non-zero should go.

Step 2: Traverse the array
i = 0 → arr[0] = 0 → skip (since it’s zero).
i = 1 → arr[1] = 1 → place at arr[j] → arr[0] = 1, increment j = 1.
Array: [1, 1, 0, 3, 12]
i = 2 → arr[2] = 0 → skip.
i = 3 → arr[3] = 3 → place at arr[1] = 3, increment j = 2.
Array: [1, 3, 0, 3, 12]
i = 4 → arr[4] = 12 → place at arr[2] = 12, increment j = 3.
Array: [1, 3, 12, 3, 12]

Step 3: Fill remaining positions with zeroes
Now j = 3. Fill from index 3 to end with zeroes:
arr[3] = 0
arr[4] = 0

Final Array:
[1, 3, 12, 0, 0]
*/
public class MoveZeroes {
    public static void moveZeroes(int[] arr) {
        int j = 0; // position for next non-zero
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }
        // Fill remaining positions with zeroes
        while (j < arr.length) {
            arr[j] = 0;
            j++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        moveZeroes(arr);

        System.out.println("Array after moving zeroes: ");
        System.out.println(Arrays.toString(arr));
    }
}
