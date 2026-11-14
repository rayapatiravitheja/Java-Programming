/* The function accepts a string ‘ str’ of length n and two characters ‘ch1’ and ‘ch2’ as its arguments . Implement the function to modify and return the string ‘ str’ in such a way that all occurrences of ‘ch1’ in original string are replaced by ‘ch2’ and all occurrences of ‘ch2’ in original string are replaced by ‘ch1’.

Assumption: String Contains only lower-case alphabetical letters.

Note:

Return null if string is null. If both characters are not present in string or both of them are same , then return the string unchanged.

Example:

Input:
Str: apples
ch1:a
ch2:p
Output:
paales
Explanation:

The ‘A’ in the original string is replaced with ‘p’, and the ‘p’ in the original string is replaced with ‘a’; thus, the output pales.
Input Format

Given in the problem statement

Constraints

No Constraints

Output Format

Given in the problem statement

Sample Input 0

hello
l
e
Sample Output 0

hleeo
Sample Input 1

innatetalent
e
n
Sample Output 1

ieeatntalnet */

//Code

import java.util.*;

public class CharacterReplace {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String str= sc.nextLine();
        char ch1 = sc.next().charAt(0);
        char ch2 = sc.next().charAt(0);
        for (int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch==ch1){
                ch=ch2;
            } else if (ch==ch2){
                ch=ch1;
            }
            System.out.print(ch);
        }
        sc.close();
    }
}
