class practicefive{
    public static void main(String[] args){

        //  Question 1
//         int n =4;
// for(int i = n;i>0;i--){
//     for(int j =0;j<i;j++){
//     System.out.print(" * ");

//     }
//     System.out.print("\n");

// }

//  Question 2 
// int sum =0;
// int n =3;
// for(int i = 0; i<n;i++){
//     sum = sum + (2*i);
// }
// System.out.println("Sum of even numbers is : ");
// System.out.println(sum);
//  first three even numbers are = 0,2,4

//  Question 3 
// int n =5;
// int mul ;
// for(int i =1;i<=10;i++){
// mul = i*n ;
//     System.out.println(n + "*" + i + "=" + mul);
// }

// Question 4
// printing in reverse order 
// int n =10;
// int mul ;
// for(int i =10;i>=1;i--){
// mul = i*n ;
//     System.out.println(n + "*" + i + "=" + mul);
// }

//  Question 5

//  factorial of 5 using for loop
// int n=5;
// int fact =1;
// for(int i =1;i<=n;i++){
// fact *= i;
// }
// System.out.println(fact);


// Question 6

//  factorial of 5 using while loop 

// int n =5 ;
// //  What is factorial of n = n * n-1 * n-2.....1
// // 5! = 5*4*3*2*1 =120

// int i =1;
// int fact =1;

// while(i<=n){
//     fact *= i;
//     i++;

// }
// System.out.println(fact);

//  Question 7

//  repeating 1st question using while loop 
// int n = 4;
// int i = n;
// while(i>0){
//     int j = 0;
//     while(j<i){
//         System.out.print(" * ");
//         j++;
       
//     }
//     System.out.print("\n");
//     i--;
// }

// question 8 
// true  we can do the one same task with the help of another loop

//  Question 9

// int n =8;
// int sum =0;
// int mul ;
// for(int i =1;i<=10;i++){
// mul = i*n ;
//     // System.out.println(n + "*" + i + "=" + mul);
//     sum = sum + mul;
    
// }
// System.out.println(sum);

//  Question 10 
// do-while loop runs at least once 

// Question 11

int n =3;
int sum =0;
int i =0;
while(i<n){
    sum = sum + 2*i;
i++;
}
System.out.println(sum);
    }
}