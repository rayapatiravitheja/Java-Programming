/* A document editing software provides various text analysis features to improve the quality of written content. One of its features is to count the number of uppercase letters used in a document. This helps users identify whether they have overused capital letters in headings, titles, or paragraphs. The editor scans every character entered by the user and counts only the uppercase English alphabets. Digits, spaces, punctuation marks, and lowercase letters are ignored. Develop a program that counts the total number of uppercase letters present in the given string.

Problem Statement

Given a string S, count the number of uppercase English letters (A–Z) present in it.

Print the total count of uppercase characters.
Input Format

A single string S.

Constraints

1 ≤ Length of S ≤ 1000
The string may contain uppercase letters, lowercase letters, digits, spaces, and special characters.
Only uppercase English alphabets (A–Z) should be counted.
Output Format

Print a single integer representing the number of uppercase letters in the string.

Sample Input 0

HeLLo
Sample Output 0

3
Sample Input 1

java
Sample Output 1

0
Sample Input 2

ChatGPT AI
Sample Output 2

6 */

//Code

import java.util.*;
public class CountUpperCase {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int c=0;
    for (int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch>='A'&&ch<='Z'){
            c++;
        }
    }
    System.out.print(c);
    sc.close();
    }
}
