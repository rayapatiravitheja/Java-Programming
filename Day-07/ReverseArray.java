/* A warehouse maintains a list of product IDs in the order they are received for storage. During a quality audit, inspectors review products in fixed-size batches of K items. To simplify the inspection process, the products within each batch must be processed in reverse order while keeping the batches in their original sequence. If the last batch contains fewer than K products, it should also be reversed. Design an efficient program to rearrange the product IDs according to the auditing requirement.

Problem Statement

Given an array of integers and an integer K, reverse the elements of the array in groups of size K. If the last group contains fewer than K elements, reverse that group as well.
Input Format

The first line contains an integer N, representing the number of elements in the array. The second line contains N space-separated integers. The third line contains an integer K, representing the group size.

Constraints

1 ≤ N ≤ 10^5
1 ≤ K ≤ N
10^9 ≤ A[i] ≤ 10^9
Output Format

Print the array after reversing every group of K elements.

Sample Input 0

6
11 22 33 44 55 66
1
Sample Output 0

11 22 33 44 55 66
Sample Input 1

9
100 200 300 400 500 600 700 800 900
6
Sample Output 1

600 500 400 300 200 100 900 800 700*/

//Code

import java.util.*;
public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        for (int i = 0; i < n; i += k) {
            int start = i;
            int end = i + k - 1;
            if (end >= n) {
                end = n - 1;
            }
            while (start < end) {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
