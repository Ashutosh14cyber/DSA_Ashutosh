package Array_Easy;
import java.util.*;
/*Left rotation by k means shifting the array k times to the left.

The first k elements move to the end of the array.

arr = [1, 2, 3, 4, 5], k = 2
Result = [3, 4, 5, 1, 2]

*/


public class LeftRotateK {
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
/*This above code is used to reverse an array or a part of it ..
 * 
 * arr = [1, 2, 3, 4, 5]
start = 0, end = 4
Swap arr[0] and arr[4] → [5, 2, 3, 4, 1]

Swap arr[1] and arr[3] → [5, 4, 3, 2, 1]

Stop when start >= end.
[5, 4, 3, 2, 1]

*/
    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // handle k > n

        // Step 1: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 2: Reverse remaining n-k elements
        reverse(arr, k, n - 1);

        // Step 3: Reverse whole array
        reverse(arr, 0, n - 1);
    }
    /*The reversal algorithm for rotation uses this function three times:

Reverse the first k elements.

Reverse the remaining n-k elements.

Reverse the whole array.

That’s how we achieve left rotation efficiently.

arr = [1, 2, 3, 4, 5]
k = 3
Step 1: Reverse first k elements
Reverse [1, 2, 3] → [3, 2, 1]

Array becomes:[3, 2, 1, 4, 5]

Step 2: Reverse remaining n-k elements
Reverse [4, 5] → [5, 4]
Array becomes:
[3, 2, 1, 5, 4]

Step 3: Reverse whole array
Reverse [3, 2, 1, 5, 4] → [4, 5, 1, 2, 3]

Final result:
[4, 5, 1, 2, 3]
*/

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter k (rotation count): ");
        int k = sc.nextInt();

        leftRotate(arr, k);

        System.out.println("Array after left rotation: ");
        System.out.println(Arrays.toString(arr));
    }
}
