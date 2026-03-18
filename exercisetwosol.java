import java.util.Scanner;
import java.util.Random;
class exercisetwosol{
    public static void main(String[] args){

System.out.println("Enter 0 For Rock , 1 For Paper, 2 For Scissor ");

        Scanner sc = new Scanner(System.in);
        int userinput = sc.nextInt();

        Random ran = new Random();
        int computerinput = ran.nextInt(3);

        if(userinput==computerinput){
            System.out.println("Match Draw!");
        }
        else if (userinput==0&&computerinput==2 || userinput == 1 && computerinput == 0 || userinput==2 && computerinput==1 ){
            System.out.println("User Wins!");
        }
        else{
            System.out.println("Computer Wins!");
        }

        System.out.println("Computer Choice :" + computerinput);

        if(computerinput==0){
            System.out.println("Computer Choice : Rock");
        }
        else if (computerinput==1){
            System.out.println("Computer Choice : Paper");

        }
        else if (computerinput==2){
            System.out.println("Computer Choice : Scissor");

        }

    }
}