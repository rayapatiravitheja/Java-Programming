/* In this program, we will learn how to find the mean of an array. Here, we are reading N elements and finding their mean element.

Input Format

The first input consists of an array size.

The Second input consists of elements of an array.

Constraints

No Constraints

Output Format

Find the Mean Value of an array.

Sample Input 0

5
9 4 1 2 3
Sample Output 0

Mean:3.80
Sample Input 1

4
9 7 2 5
Sample Output 1

Mean:5.75 */

//Code

import java.util.*;
public class Solution9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        double avg = 0;
        for(int i=0;i<n;i++){
            sum += arr[i];
            avg = (double)sum/n;
            
        }
        System.out.printf("Mean:%.2f",avg);
        sc.close();
    }
}
