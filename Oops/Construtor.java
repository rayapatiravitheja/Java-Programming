/* Write a Java program to create a class called "Person" with a name and age attribute. Create two instances of the "Person" class, set their attributes using the constructor, and print their name and age along with the given statements.

Input Format

Input consists of String and Integer.

Constraints

age limits should be below 35.

Output Format

Execute the inputs along with the given statements.if the age is above 35 execute the statement "Dear User,Kindly Enter the valid Input..."

Sample Input 0

Guna
25
Sample Output 0

Welcome User!!!Here you Information
You details are,
My name is Guna
My age is 25
Sample Input 1

Pradeeba
45
Sample Output 1

Dear User,Kindly Enter the valid Input... */

//Code
package Oops;
import java.util.*;
public class Construtor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int n = sc.nextInt();
        if(n<35){
            System.out.println("Welcome User!!!Here you Information");
            System.out.println("You details are,");
            System.out.println("My name is "+str);
            System.out.println("My age is "+n);
        } else {
            System.out.println("Dear User,Kindly Enter the valid Input...");
        }
        sc.close();
    }
}
