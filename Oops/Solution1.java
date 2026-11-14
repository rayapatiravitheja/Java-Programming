/*
Write a Java program to create a class called "Employee" with a name, job title, and salary attributes, and methods to calculate and update current salary of the employee after getting hike.

Input Format

Input consists of two String and two Integer.
First input corresponds to employee name.
Second input corresponds to empoyee job role.
Third input corresponds to employee initial salary.
Fourth input corresponds to the employee hike percentage value.
Constraints

salary should not below 50000k

Output Format

Execute the output in the given format.If the given data is not match with the required limits execute the statement "Dear Employee,Salary Increment only for above 50000k."

Sample Input 0

Pradeeba
Software Engineer
65000
12
Sample Output 0

Dear Employee,Here Your Details!!!!
Employee Name:Pradeeba
Employee Role:Software Engineer
Employee Salary:65000.00
After hike,Employee Salary:72800.00
Sample Input 1

Venky
Business Analyst
45000
23
Sample Output 1

Dear Employee,Salary Increment only for above 50000k.
 */

//Code

package Oops;

import java.util.*;
class Employee{
    String name;
    String job;
    int sal;
    int hike;
    void display1(String name, String job, int sal){
        System.out.println("Dear Employee,Here Your Details!!!!");
        System.out.println("Employee Name:"+name);
        System.out.println("Employee Role:"+job);
        System.out.printf("Employee Salary:%.2f",(float)(sal));
    }
} 
class Employee2 extends Employee{
    int sal;
    int hike;
    void display2(int sal, int hike){
        int p = sal*hike/100;
        int t=p+sal;
        System.out.printf("\nAfter hike,Employee Salary:%.2f",(float)(t));
    }
}

public class Solution1 {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String job = sc.nextLine();
        int sal = sc.nextInt();
        int hike = sc.nextInt();
        if(sal<50000){
            System.out.println("Dear Employee,Salary Increment only for above 50000k.");
        } else {
            Employee2 obj = new Employee2();
            obj.display1(name, job, sal);
            obj.display2(sal,hike);
        }
        sc.close();
    }
}
