package Array_Easy;
/*You are given an array where:

One number appears once.

Another number appears twice.

All other numbers appear exactly once.

👉 Task: Identify both numbers.*/

/*🔹 Approach (Step-by-Step Workflow)
Traverse the array and use a frequency map (HashMap in Java, dictionary in Python).

Count occurrences of each number.

After traversal:

The number with frequency 2 → appears twice.

The number with frequency 1 → appears once.

👉 Time Complexity: 
𝑂(𝑛), Space Complexity: 𝑂(𝑛).*/
import java.util.*;

public class FindOnceTwice {
    public static void findNumbers(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);/* Putting the array into the Hash map..but not whole array..We are not putting the whole array into the HashMap.
            
Instead, we are building a frequency counter — a map that tells us how many times each number appears.*/
        /*Example Dry Run
Array: [4, 3, 3, 1]

Start: freq = {} (empty map).

First 4:

getOrDefault(4, 0) → 0

0 + 1 = 1

put(4, 1) → map = {4=1}

First 3:

getOrDefault(3, 0) → 0

0 + 1 = 1

put(3, 1) → map = {4=1, 3=1}

Second 3:

getOrDefault(3, 0) → 1

1 + 1 = 2

put(3, 2) → map = {4=1, 3=2}

Next 1:

getOrDefault(1, 0) → 0

0 + 1 = 1

put(1, 1) → map = {4=1, 3=2, 1=1}

👉 Final map: {4=1, 3=2, 1=1}

4 appears once

3 appears twice

1 appears once*/
        }
        
        int once = -1, twice = -1;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                once = entry.getKey();//key here is the freq and value is the number
            } else if (entry.getValue() == 2) {
                twice = entry.getKey();
            }
        }
        /*Example
         * HashMap<Integer, String> map = new HashMap<>();
            map.put(1, "Ashutosh");
            map.put(2, "DSA");

          for (Map.Entry<Integer, String> entry : map.entrySet()) {
          System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
}
 */
        
        System.out.println("Appears once: " + once);
        System.out.println("Appears twice: " + twice);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        findNumbers(arr);
    }
}
