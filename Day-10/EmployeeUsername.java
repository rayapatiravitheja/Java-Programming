/* A multinational company has developed an online employee portal where every employee must create a unique username before accessing the system. During registration, the HR department noticed that many employees accidentally entered usernames containing spaces, causing login failures and database inconsistencies. To improve the registration process, the company wants to validate usernames before they are stored. A valid username should not contain any blank spaces between characters. If one or more spaces are found, the username must be rejected. Develop a program to determine whether a given username is valid or invalid based on this condition.

Problem Statement

Given a string representing an employee's username, determine whether it contains any space characters.

If the username contains no spaces, print "Valid Username".
Otherwise, print "Invalid Username".
Input Format

A single string S representing the username.

Constraints

1 ≤ Length of S ≤ 100
Username may contain uppercase letters, lowercase letters, digits, underscores, and spaces.
Output Format

Print:

Valid Username if the string contains no spaces.
Invalid Username otherwise.
Sample Input 0

John_Doe123
Sample Output 0

Valid Username
Sample Input 1

JohnDoe
Sample Output 1

Valid Username */

//Code

import java.util.*;
public class EmployeeUsername {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if(s.contains(" ")) {
            System.out.print("Invalid Username");
        } else {
            System.out.print("Valid Username");
        }
        sc.close();
    }
}
