/* Given an array arr[], the task is to find the count of array elements whose perfect square are already present in the array. and find the sum of all the perfect square elements present in the array.

Input Format

First input Corresponds to the array size. Second input Corresponds to the array elements.

Constraints

No Constraints

Output Format

Find the count of perfect square and sum of the perfect square values.

Sample Input 0

6
1 2 3 4 5 9
Sample Output 0

The Perfect Square Values are 1 4 9
The Number of Perfect Squares are 3
The Sum of Perfect Square is 14
Sample Input 1

3
2 36 49
Sample Output 1

The Perfect Square Values are 36 49
The Number of Perfect Squares are 2
The Sum of Perfect Square is 85 */

//Code

import java.util.*;

public class Solution3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        int sum = 0;

        System.out.print("The Perfect Square Values are ");

        for (int i = 0; i < n; i++) {
            int root = (int) Math.sqrt(arr[i]);
            if (root * root == arr[i]) {
                System.out.print(arr[i] + " ");
                count++;
                sum += arr[i];
            }
        }

        System.out.println();
        System.out.println("The Number of Perfect Squares are " + count);
        System.out.println("The Sum of Perfect Square is " + sum);

        sc.close();
    }
}