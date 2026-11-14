/* A language learning application helps students improve their pronunciation and vocabulary by analyzing the words they enter. One of its features is to identify how many vowels are present in each word or sentence, as vowels play a significant role in pronunciation. The application accepts words from users of different age groups and displays the total vowel count instantly. This feature also helps learners understand vowel patterns in English words. To ensure the analysis is accurate, the application considers both uppercase and lowercase vowels. Develop a program that counts the total number of vowels present in the given string.

Problem Statement

Given a string S, count the total number of vowels present in it.

        The vowels are:

        A, E, I, O, U, a, e, i, o, u

Print the total count of vowels.
Input Format

A single string S.

Constraints

1 ≤ Length of S ≤ 1000
The string may contain uppercase letters, lowercase letters, digits, spaces, and special characters.
Only English vowels (a, e, i, o, u) are counted.
Output Format

Print a single integer representing the number of vowels present in the string.

Sample Input 0

AEIOU
Sample Output 0

5
Sample Input 1

bcdfgh
Sample Output 1

0
Sample Input 2

Hello World
Sample Output 2

3 */

//Code


import java.util.*;

public class Countthenumber {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        int c=0;
        for(int i=0;i<s.length();i++){
            char ch = Character.toLowerCase(s.charAt(i));
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                c++;
            }
        }
        System.out.print(c);
        sc.close();
    }
}
