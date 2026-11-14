/* A retail company stores the monthly sales revenue of its branch offices in an array. At the end of every quarter, the management recognizes the best-performing branch with a special award. For the next level of appreciation, they also need to identify the branch with the second-highest distinct sales. Since multiple branches may record the same revenue, duplicate values should not be considered separately. The system should efficiently process large datasets and return the second-largest unique sales value. If no second-largest distinct value exists, the system should return -1.

Problem Statement

Given an integer array representing the sales revenue of different branches, find the second largest distinct element in the array.

If a second largest distinct element does not exist, print -1.
Input Format

The first line contains an integer N, representing the number of elements. The second line contains N space-separated integers.

Constraints

1 ≤ N ≤ 10^5
-10^9 ≤ A[i] ≤ 10^9
Output Format

Print the second largest distinct element. If it does not exist, print -1.

Sample Input 0

6
100 25 75 60 80 90
Sample Output 0

90
Sample Input 1

5
5 5 5 5 5
Sample Output 1

-1 */

//Code

import java.util.*;
public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            long num = sc.nextLong();

            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        if (second == Long.MIN_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(second);
        }
        sc.close();
    }
}
