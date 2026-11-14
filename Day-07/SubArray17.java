/* Given a sequence of integers, referred to as ‘nums’, and another integer ‘k’, the task is to find the total count of subarrays where the sum equals ‘k’. A subarray is defined as a continuous, non-empty sequence of elements within the array.

Example 1:

Input: nums = [1,1,1], k = 2

Output: 2

Example 2:

Input: nums = [1,2,3], k = 3

Output: 2

Constraints:

The length of ‘nums’ is between 1 and 2 * 10^4 inclusive. Each element in ‘nums’ is between -1000 and 1000 inclusive. ‘k’ is between 10^7 and 10^7 inclusive.

Input Format

Given in the problem statement

Constraints

No Constraints

Output Format

Given in the problem statement

Sample Input 0

5
7 8 9 1 2
10
Sample Output 0

1 */

//Code

import java.util.*;

public class SubArray17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                if (sum == k) {
                    count++;
                }
            }
        }

        System.out.print(count);
        sc.close();
    }
}