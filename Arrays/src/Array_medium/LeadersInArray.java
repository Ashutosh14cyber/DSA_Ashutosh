package Array_medium;
/*🎯 Problem Statement
An element is called a leader if it is greater than or equal to all elements to its right.
We need to print all leaders in the array.

Example:
Input → [16, 17, 4, 3, 5, 2]  
Output → [17, 5, 2]

*🔹 Step‑by‑Step Logic
Start from the rightmost element → it is always a leader.

Keep track of the maximum element seen so far (maxFromRight).

Traverse the array from right to left:

If arr[i] >= maxFromRight, then arr[i] is a leader.

Update maxFromRight = arr[i].

Collect leaders and print them in correct order.
*/
import java.util.*;

public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        int n = arr.length;

        List<Integer> leaders = new ArrayList<>();
        int maxFromRight = arr[n - 1]; // rightmost element is always a leader
        leaders.add(maxFromRight);

        // Traverse from right to left
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= maxFromRight) {
                leaders.add(arr[i]);
                maxFromRight = arr[i];
            }
        }

        // Reverse to maintain original order
        Collections.reverse(leaders);

        System.out.println("Leaders: " + leaders);
    }
}
