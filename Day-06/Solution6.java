/* Write a program to find the maximum element in an array.

Input Format

Input consists of 1 integer and 1 array. Integer corresponds to the size of the array.

Constraints

No Constraints

Output Format

Find max value in the array.

Sample Input 0

4
67
33
89
45
Sample Output 0

Max=89
Sample Input 1

7
9
14
23
2
11
4
6
Sample Output 1

Max=23 */

//Code

import java.util.*;

public class Solution6 {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.print("Max="+max);
        sc.close();
    }
}