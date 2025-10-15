// Develop a program that prints the multipliation table for a given number.

import java.util.Scanner;

class Multipliationtable{
  public static void main(String[] args) 
  {
    printMultiplicationTable();

  }

  public static void printMultiplicationTable(){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int n = sc.nextInt();

    for(int i = 1; i<= 10; i++)
      {
          int mul = n * i;
          System.out.println(n +" * "+ i + " = " + mul );
      }

  }


}