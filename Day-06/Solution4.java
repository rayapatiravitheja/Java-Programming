/* Write a program to reverse an array.

Input Format

Input consists of 1 integer and 1 array.

Constraints

No Constraints

Output Format

The first integer corresponds to the size of the array.

Sample Input 0

5
1
2
3
4
5
Sample Output 0

Reversed array is:
5
4
3
2
1 */

//Code

import java.util.*;

public class Solution4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Reversed array is:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.println(arr[i]);
        }

        sc.close();
    }
}