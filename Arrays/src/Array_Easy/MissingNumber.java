package Array_Easy;
/*You are given an array of size n containing numbers from 1 to n+1, but one number is missing.
👉 Task: Find the missing number.
arr = [1, 2, 4, 5, 6]
Missing = 3
Sum Formula Method (Optimal)
Formula for sum of first n natural numbers:

Sum=𝑛⋅(𝑛+1)/2
Compute expected sum for 1..n+1.

Subtract actual sum of array.

Result = missing number.

Time: O(n)
Space: O(1)
OR...
XOR Method (Trick Approach)
XOR all numbers from 1..n+1.

XOR with all elements of array.

Remaining value = missing number.

Time: O(n)
Space: O(1)
*/
public class MissingNumber {
//SUM METHOD 
	
	    public static int findMissing(int[] arr, int n) {
	        int expectedSum = (n+1) * (n+2) / 2; // sum of 1..n+1
	        int actualSum = 0;
	        for (int num : arr) {
	            actualSum += num;
	        }
	        return expectedSum - actualSum;
	    }

	    public static void main(String[] args) {
	        int[] arr = {1, 2, 4, 5, 6};
	        int n = arr.length; // 5 elements, numbers should be 1..6
	        System.out.println("Missing number: " + findMissing(arr, n));
	    }
	}

//OR XOR METHOD

/*public class MissingNumberXOR {
    public static int findMissing(int[] arr, int n) {
        int xorAll = 0;
        int xorArr = 0;

        // XOR from 1 to n+1
        for (int i = 1; i <= n + 1; i++) {
            xorAll ^= i;
        }

        // XOR all elements in array
        for (int num : arr) {
            xorArr ^= num;
        }

        // Missing number = xorAll ^ xorArr
        return xorAll ^ xorArr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6}; // numbers from 1 to 6, missing 3
        int n = arr.length;
        System.out.println("Missing number: " + findMissing(arr, n));
    }
}
*/
