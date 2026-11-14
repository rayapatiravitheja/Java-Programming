/* A university conducts an annual coding competition where the scores of all participants are stored in an array. While the top two performers receive Gold and Silver medals, the organizing committee also needs to identify the third-highest distinct scorer for the Bronze medal. Since multiple students may achieve the same score, duplicate scores should only be counted once. The evaluation system must efficiently process large datasets and accurately determine the third-highest unique score. If fewer than three distinct scores are available, the system should return -1.

Problem Statement
Given an integer array representing the scores of participants, find the third largest distinct element in the array.

If a third largest distinct element does not exist, print -1.
Input Format

The first line contains an integer N, representing the number of elements. The second line contains N space-separated integers.

Constraints

1 ≤ N ≤ 10^5
10^9 ≤ A[i] ≤ 10^9
Output Format

Print the third largest distinct element. If it does not exist, print -1.

Sample Input 0

7
100 90 80 70 60 50 40
Sample Output 0

80
Sample Input 1

6
5 5 5 5 5 5
Sample Output 1

-1
Sample Input 2

8
25 40 60 80 80 50 40 70
Sample Output 2

60 */

//Code

import java.util.*;

public class ThirdLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long num = sc.nextLong();
            if (num == first || num == second || num == third) {
                continue;
            } if (num > first) {
                third = second;
                second = first;
                first = num;
            } else if (num > second) {
                third = second;
                second = num;
            } else if (num > third) {
                third = num;
            }
        }
        if (third == Long.MIN_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(third);
        }

        sc.close();
    }
}
