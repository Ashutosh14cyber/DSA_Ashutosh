package Array_medium;
/*Given an array of size n, find the majority element — the element that appears more than ⌊n/2⌋ times.
If no such element exists, return -1.

🔹 Approaches
1. Brute Force (O(n²))
Count frequency of each element by scanning the array repeatedly.

If any count > n/2 → return that element.

Otherwise return -1.
👉 Slow, not used in practice.

2. HashMap / Dictionary (O(n), O(n))
Count occurrences using a map.

If any element’s count > n/2 → return it.

Else return -1.

3. Boyer–Moore Majority Vote Algorithm (Optimal, O(n), O(1))
Step 1: Find a candidate element.

Step 2: Verify if it’s actually majority.

If yes → return candidate.

Else → return -1.
*/
public class MajorityElement {
    public static int majorityElement(int[] nums) {
        int candidate = -1, count = 0;

        // Step 1: Find candidate
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Step 2: Verify candidate
        count = 0;
        for (int num : nums) {
            if (num == candidate) count++;
        }

        if (count > nums.length / 2) {
            return candidate;
        } else {
            return -1;
        }
    }
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};
        System.out.println(majorityElement(arr)); // Output: 2
    }
}
/*Step 1: Candidate Selection (Boyer–Moore Voting)
We loop through the array once to find a candidate that might be the majority.

if (count == 0)  
→ No current candidate, so pick the current number as candidate.
→ Reset count = 1.

else if (num == candidate)  
→ Current number matches candidate → increase count.
→ Candidate gets stronger support.

else (different number)  
→ Current number is different → decrease count.
→ Candidate loses support.

👉 At the end of this loop, we have a potential candidate.



Step 2: Verification
Now we check if the candidate is actually majority.

Reset count = 0.

Loop again through array: count how many times candidate appears.

If count > n/2 → return candidate.

Else → return -1.


***************************************************************************
Example Dry Run
Array = [2, 2, 1, 1, 2, 2, 2]

Candidate Selection
Start: candidate=-1, count=0

num=2 → candidate=2, count=1

num=2 → count=2

num=1 → count=1

num=1 → count=0

num=2 → candidate=2, count=1

num=2 → count=2

num=2 → count=3

👉 Candidate = 2

Verification
Count occurrences of 2 = 5
n=7 → n/2=3.5 → 5 > 3.5 → valid majority.

✅ Answer = 2
*/