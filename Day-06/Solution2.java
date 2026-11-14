/* Write a program to count the number of even and odd elements in an array.

Input Format

Input consists of 1 integer and 1 array.

Integer corresponds to the size of the array.

Constraints

No Constraints

Output Format

The output consists of integers

Sample Input 0

3
1
2
3
Sample Output 0

Odd: 2
Even: 1
Sample Input 1

5
1
21
3
7
46
Sample Output 1

Odd: 4
Even: 1 */

//Code

import java.util.*;
public class Solution2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int even_count = 0;
        int odd_count = 0;
        for (int i=0;i<n;i++){
            if(arr[i]%2==0){
               even_count++; 
            } else {
                odd_count++;
            }
        }
        System.out.println("Odd: "+odd_count);
        System.out.println("Even: "+even_count);
        sc.close();
    }
}
