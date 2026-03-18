import java.util.Scanner;
class forloop{
    public static void main (String[] args){

        // System.out.println("Printing numbers from 1 to 5 using for loop : ");
        // for(int i = 0; i<=5; i++){
        //     System.out.println(i);
    //  Quick Quiz 

    //  2i = Even Numbers = 0, 2, 4, 6, 8
    // 2i+1 = Odd Numbers = 1,3,5,7,9


    // int n = 3;
    // for (int i = 0; i<n;i++){
    //     System.out.println(2*i+1);
    // }

/*
    System.out.println("Decrementing for loop: ");
    for (int i =5;i>0;i--){ //i!=0
        System.out.println(i);
    }
*/

    // Quick Quiz 2
Scanner sc = new Scanner(System.in);
System.out.println("Please enter the n numbers : ");
int n  = sc.nextInt();
System.out.println("The Reverse Order Of N Numbers Are : ");
for(int i = n ; i>0;i--){
    System.out.println(i);
}

        }
    }
