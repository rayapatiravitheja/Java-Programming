/* Write the program to find the second-largest element in the array.

Input Format

Input consists of 1 integer and 1 array. Integer corresponds to the size of the array.

Constraints

No Constraints

Output Format

Find the second largest number

Sample Input 0

3
1
3
2
Sample Output 0

The Second Largest Number is 2
Sample Input 1

4
11
44
22
55
Sample Output 1

The Second Largest Number is 44 */

//Code

import java.util.*;

public class Solution8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int size = scanner.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println("The Second Largest Number is " + secondLargest);
        
        scanner.close();
    }
}