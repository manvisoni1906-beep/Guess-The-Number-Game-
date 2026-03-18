import java.util.Scanner;
class switchcode {
    public static void main (String[] args){
        int age;
Scanner sc = new Scanner(System.in);
            System.out.println("Please enter the age : ");
age = sc.nextInt();

//  var can be an integer, string and char in java
switch(age){
    case 18:
            System.out.println("You are going to become an adult! ");
break;
            
case 23: 
            System.out.println("You are going to join a job! ");
break;

case 60 : 
            System.out.println("You are going to retired! ");
            break;

            default: 
            System.out.println("Enjoy your life! ");


}

            System.out.println("Thanks for using my java code ! ");

//  If - Else if ladder
        // if (age>56){
        //     System.out.println("You are experienced!");
        // }
        // else if (age>46){
        //     System.out.println("You are semi-experienced!");

        // }
        // else if (age>36){
        //     System.out.println("You are semi-semi-experienced!");

        // }
        // else{
        //     System.out.println("You are not experienced!");

        // }

    }
}