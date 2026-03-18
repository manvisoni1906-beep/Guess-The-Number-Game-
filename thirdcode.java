import java.util.Scanner;
class thirdcode {

    public static void main (String[] args){
System.out.println("Taking input from the user ");

// system.in means we are taking input with the help of keyboard
  Scanner sc = new Scanner(System.in);
 
//   System.out.println("Enter the value of number 1 :");
   // It will take integer value from the user
//   int a = sc.nextInt();
// taking float value
// float a = sc.nextFloat();
//   System.out.println("Enter the value of number 2 :");
//   int b = sc.nextInt();
// float b = sc.nextFloat();
// adding both values
//   int sum = a+b;
// float sum = a+b;
// System.out.println("The sum of a and b is : "+sum );

// It is used to check the validity of the expression which means that if user enter the correct int value or not
// boolean b1 = sc.hasNextInt();
// System.out.println(b1);

// Basically, it is when compiler reads only first word or letter it doest not read the sentence after the space given in the program
// String str = sc.next();
// System.out.println(str);

// but if we want the java compiler reads and prints the whole sentence then we use nextline() function
String str1 = sc.nextLine();
System.out.println(str1);
    }
}