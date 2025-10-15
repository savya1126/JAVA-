import java.util.Scanner;

class Person{
    String name;
    int age;
}

public class sayname
{

   public static void main(String args[])

   {
         Scanner sc = new Scanner(System.in);
         Person p = new Person();

        System.out.println("Enter Your Name- ");
        p.name = sc.nextLine();

         System.out.println("Enter Your age- ");
        p.age = sc.nextInt();

        System.out.println("Hello "+p.name+" you are "+p.age+" years old");

        sc.close();

   }
    


}

//Write a program to ask the user’s name and age, then print:
//Hello <name>, you are <age> years old.