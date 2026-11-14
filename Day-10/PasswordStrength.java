/* A leading financial institution is launching a secure online banking portal for its customers. During testing, the cybersecurity team observed that many users were creating weak passwords, making their accounts vulnerable to unauthorized access. To improve account security, the bank has decided to implement a basic password validation rule before allowing users to register. According to the security policy, a password must contain at least 8 characters. Passwords shorter than 8 characters are considered weak and must be rejected. Develop a program to validate whether a given password satisfies the minimum length requirement.

Problem Statement

Given a string representing a user's password, determine whether it is Strong or Weak based on its length.

If the password length is greater than or equal to 8, print "Strong Password".
Otherwise, print "Weak Password".
Input Format

A single string S representing the password.
Constraints

1 ≤ Length of S ≤ 100
The password may contain uppercase letters, lowercase letters, digits, and special characters.
Spaces are considered valid characters if present.
Output Format

Strong Password if the password length is at least 8.
Weak Password otherwise.
Sample Input 0

Admin123
Sample Output 0

Strong Password
Sample Input 1

Hello12
Sample Output 1

Weak Password */

//Code

import java.util.*;
public class PasswordStrength {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        if(s.length()>=8){
            System.out.print("Strong Password");
            
        } else{
            System.out.print("Weak Password");
        }
        sc.close();
    }
}
