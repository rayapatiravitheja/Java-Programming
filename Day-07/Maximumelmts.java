/* Given an array and a integer k.we need to find the maximum element in each of the contiguous subarrays.

Input Format

Input: 2 4 7 1 6 3 K=3

Constraints

No Constraints

Output Format

Output:7776

The subarrays will be [2,4,7], [4,7,1],[7,1,6] and [1,6,3]. The maximum numbers from the subarrays are

7 7 7 6

Sample Input 0

6
2 4 7 1 6 3
3
Sample Output 0

7 7 7 6
Sample Input 1

6
2 4 7 1 6 3
2
Sample Output 1

4 7 7 6 6 */

//Code

import java.util.*;
public class Maximumelmts {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        for (int i=0;i<=n-k;i++) {
            int max = arr[i];
            for (int j=i;j<=i+k-1;j++) {
                if (arr[j]>max) {
                    max=arr[j];
                }
            }
            System.out.print(max + " ");
        }
        sc.close();
    }
}
