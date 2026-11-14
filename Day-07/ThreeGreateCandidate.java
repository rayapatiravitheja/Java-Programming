/* A multinational company is hiring for a high-priority project and has recorded the performance scores of all applicants in an array. To build the strongest team, the HR department must select three candidates whose combined performance yields the highest possible value. Some candidates have negative scores due to penalties in technical and behavioral assessments. Interestingly, selecting two candidates with negative scores along with one highly positive scorer may sometimes produce a better overall result. Your task is to determine the maximum product that can be obtained by choosing any three candidates.

Note: This problem is based on finding the maximum product of any three elements.
Problem Statement

Given an array of integers representing candidate performance scores, find the maximum product that can be obtained by multiplying any three distinct elements from the array.
Input Format

The first line contains an integer N, representing the number of candidates.
The second line contains N space-separated integers representing the candidate scores.
Constraints

No Constraints

Output Format

Print a single integer representing the maximum product of any three elements.

Sample Input 0

5
0 1 2 3 4
Sample Output 0

24
Sample Input 1

7
9 8 7 6 5 4 3
Sample Output 1

504 */

//Code

import java.util.*;

public class ThreeGreateCandidate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        long product1 = 1L * arr[n - 1] * arr[n - 2] * arr[n - 3];
        long product2 = 1L * arr[0] * arr[1] * arr[n - 1];

        System.out.println(Math.max(product1, product2));
   
sc.close();
    }
}
