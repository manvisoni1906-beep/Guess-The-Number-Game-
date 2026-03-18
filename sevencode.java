import java.util.Scanner;
class sevencode{
    public static void main (String[] args){
        // A String is a sequence of characters 
        // String name = new String("Manvi");
        /*
        String name = "Pulkit";
        System.out.print("The name is :");
        System.out.println(name);
        int a =90;
        float b = 87.5674f;
        // They both work same 
        System.out.printf("The value of a is %d and the value of b is 8.2%f ",a,b);// %d is format specifier
        System.out.printf("The value of a is %d and the value of b is %f ",a,b);// %d is format specifier
        System.out.format("The value of a is %d and the value of b is %f ",a,b);// %d is format specifier
*/
Scanner sc = new Scanner (System.in);
System.out.println("Please enter a line : ");
String st = sc.nextLine();
System.out.println(st);
    }
}