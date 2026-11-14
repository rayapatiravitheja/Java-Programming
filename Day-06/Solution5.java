/* Sheela wants to find the common data in the two different lists. Could you please help to find it and implement the program. Both lists are non Duplicate data

Note-if the data are not found from the list return the Statement Data Not found.

Input Format

First Input Corresponds to the array size. Second Input Corresponds to the array elements of arr1. Third Input corresponds to the array elements of arr2.

Constraints

No Constraints

Output Format

Find the common datas from the two lists.

Sample Input 0

4
a b e f
e d h a
Sample Output 0

The Common data are a e
Sample Input 1

4
m o d g
a b c e
Sample Output 1

Data Not Found */

//Code

import java.util.*;
public class Solution5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char arr1[] = new char[n];
        char arr2[] = new char[n];
        for (int i=0;i<n;i++){
            arr1[i] = sc.next().charAt(0);
        }
        for (int j=0;j<n;j++){
            arr2[j] = sc.next().charAt(0);
        }
        int count =1;
        String a="";
        for (int i=0;i<n;i++) {
            for (int j=0;j<n;j++) {
                if (arr1[i]==arr2[j]){
                    a+=(arr1[i]+" ");
                    count++;
                }
            }
        }
        if(count==1){
            System.out.print("Data Not Found");
        }else{
            System.out.println("The Common data are "+a);
        }
        sc.close();
    }
}
