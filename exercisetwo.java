import java.util.Scanner;
import java.util.Random;
class exercisetwo{
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        Random rand = new Random();

System.out.println("Please enter 0 for  rock , 1 for paper , 2 for Scissors : ");        
int user = sc.nextInt();
//  computer will choose random number like 0 , 1 ,2 

int computer = rand.nextInt(3);
System.out.println("Computer Choose : " + computer );

if(user == computer ){
    System.out.println("Match Draw ");

}
    else if (user == 0 && computer == 2 || user == 1 && computer == 0 || user == 2 && computer ==1){
    System.out.println("You Win! ");
}else {
    System.out.println("Computer Wins! ");
}

    }
}