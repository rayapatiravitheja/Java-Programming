/* Write a Java program to create a class called "Dog" with a name and breed attribute. Create two instances of the "Dog" class, set their attributes using the constructor and modify the attributes using the setter methods and print the updated values.

Input Format

Input Consists of two String

Constraints

No Constraints

Output Format

Execute the inputs along with the given statements.

Sample Input 0

Henry
Bulldog
Sample Output 0

Hello User,Here Your Information!!!!
Dog Name is Henry
Breed is Bulldog */

//Code

package Oops;
import java.util.*;

public class getterandsetter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        System.out.println("Hello User,Here Your Information!!!!");
        System.out.println("Dog Name is "+str1);
        System.out.println("Breed is "+str2);
        sc.close();
    }
}
