/*Write a program to execute the statement of given input.

Input Format

input consist of string
Constraints

No Constraints

Output Format

executes the given string input
Sample Input 0

welcome to c programming language
Sample Output 0

welcome to c programming language */

//Code

import java.util.*;
public class Q1 {
    public static void main(String args[] ) throws Exception {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.print(str);
        sc.close();
    }
}
