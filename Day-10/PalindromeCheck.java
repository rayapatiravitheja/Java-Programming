/* A mobile puzzle game challenges players to enter words that read the same from both directions. Whenever a player submits a word, the game automatically checks whether it is a palindrome. If the word remains unchanged when read from left to right and right to left, the player earns bonus points and advances to the next level. Otherwise, the player is prompted to try another word. To make the game fair, the validation is case-sensitive and considers every character in the input. Develop a program to determine whether the given string is a palindrome.

Problem Statement

Given a string S, determine whether it is a palindrome.

A string is called a palindrome if it reads the same forward and backward.
Print "Palindrome" if the string is a palindrome.
Otherwise, print "Not Palindrome".
Input Format

A single string S.

Constraints

1 ≤ Length of S ≤ 1000
The string contains only English alphabets.
Comparison is case-sensitive.
Output Format

Print:

Palindrome if the string is a palindrome.
Not Palindrome otherwise.
Sample Input 0

madam
Sample Output 0

Palindrome
Sample Input 1

world
Sample Output 1

Not Palindrome
Sample Input 2

Madam
Sample Output 2

Not Palindrome */

//Code

import java.util.*;
public class PalindromeCheck {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        String str = "";
        for (int i=s.length()-1;i>=0;i--){
            str+=s.charAt(i);
        }
        if (str.equals(s)){
            System.out.print("Palindrome");
        } else {
            System.out.print("Not Palindrome");
        }
        sc.close();
    }
}
