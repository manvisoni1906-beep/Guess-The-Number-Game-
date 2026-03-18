import java.util.Scanner;
class practicesfour{
    public static void main (String[] args){
        //  Question 1 
        //  It will generate an error as it is assigning value if(a=11) in the if condiiton 

        // Question 2
//  int marks_1;
//  int marks_2;
//  int marks_3;

 
//  System.out.println("Please enter your marks in java:");
// marks_1 = sc.nextInt();

//  System.out.println("Please enter your marks in mathematics foundation:");
// marks_2 = sc.nextInt();

//  System.out.println("Please enter your marks in python:");
// marks_3 = sc.nextInt();


// int total = marks_1+marks_2+marks_3;
// double percent = (total/300.0)*100;
// System.out.println("Overall percentage is : " + percent);

// if(percent>=40 && marks_1>=33 && marks_2>=33 && marks_3>=33){
//  System.out.println("Congratulations, You have been promoted!");

// }
// else{
//  System.out.println("Sorry, You have not been promoted. Please try again");

// }

// Question 3
// Scanner sc = new Scanner (System.in);
// float tax = 0;
// System.out.println("Please enter your income: ");
// float income;

// income = sc.nextFloat();
// if(income<2.5f){
//     tax = tax+0;
// }
// else if(income>2.5f && income<=5f){
//     tax = tax + 0.05f *(income-2.5f);

// }
// else if (income>5f && income<=10.0f){
//    tax = tax + 0.05f * (5.0f - 2.5f);
//    tax = tax + 0.2f * (income - 5f);

// }
// else if (income>10.0f){
//     tax = tax + 0.05f * (5.0f - 2.5f);
//     tax = tax + 0.2f * (10.0f - 5.0f);
//     tax = tax + 0.3f * (income - 10.0f);
// }
// System.out.println("Total tax paid by the employee is : "+ tax);

// Question 4
// System.out.println("Please enter a day :");
Scanner sc = new Scanner (System.in);
// int day = sc.nextInt();

// switch(day){
//     case 1 : System.out.println("Monday");
//     break;
//     case 2 : System.out.println("Tuesday");
//     break;
//     case 3 : System.out.println("Wednesday");
//     break;
//     case 4 : System.out.println("Thursday");
// break;
//     case 5 : System.out.println("Friday");
// break;
//     case 6 : System.out.println("Saturday");
// break;
//     case 7 : System.out.println("Sunday");
// break;
// default:
//     System.out.println("Not a valid day!");
    

//  Question 6 
System.out.println("Please enter the website name: ");
String website = sc.next();
if(website.endsWith(".org")){
    System.out.println("This is an organisational website!");
}
else if (website.endsWith(".com")){
    System.out.println("This is a commercial website !");

}
else if(website.endsWith(".in")){
    System.out.println("This is an indian website!");

}
    }
}
    
    
