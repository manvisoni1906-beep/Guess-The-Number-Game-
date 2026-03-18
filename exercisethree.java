import java.util.Scanner;
import java.util.Random;

class games{
private int computer_input ;
int user_input;
int check_correct;
private int noofGuesses;


    games(){
        Random random = new Random(); // Creating an object...
computer_input =random.nextInt(100);
// System.out.println("The Computer Choice Is : "+computer_input);
    }

int getcomp(){
    return computer_input;
}

void takeinput(){
    System.out.println("Please Guess the number: ");
    Scanner sc = new Scanner(System.in);// Creating an object...
     user_input = sc.nextInt();// Input the integer value...
     
     System.out.println("The User Choice Is : "+user_input);
}


// int getinput(int input){
//     return user_input;
// }

void correctnumber(){
    
    if(computer_input== user_input){
System.out.println("You choose a correct number!");
    }
    else if (computer_input>user_input){
        System.out.println("Please Think For a Higher Number!");
    }
    else if (computer_input<user_input){
        System.out.println("Please Think for a Smaller  Number!");
    }
   
}

void setGuesses(int guess){
noofGuesses = guess;

}

int getGuesses(){
    return noofGuesses;
}

int count_score(){
    int score = 100 -(noofGuesses*10);// 100 - 2*10 = 100-20 = 80 score and if noofguesses 1 = 100 - 1*10 100-10 =90 score
    return score;
}

void score_percent (){
    int score = count_score();// int score =80
    if (score>=90){
        System.out.println("You are a pro player!");
    }
    else if(score>=80){
        System.out.println("You are a good player!");
        
    }
    else if(score>=70){
        System.out.println("You are a Nice player!");

    }
    else{
        System.out.println("Nice Try! please play again for a better score !");

    }
}
}


class exercisethree{
    public static void main(String[] args){
        /*

        Create a class game, which allows a user to play "Guess The Number"
        game once. Game should have the following methods:
1. constructor() to generate the random number
2. take userinput() to  take a user input of number
3. iscorrectNumber() to detect whether the number entered by the user is true
4. getters and setters for no of guesses 
Use properties such as noOfGuesses(int) etc to get this task done !

        */


       games gm = new games(); // Creating an object of the class....
//       gm.takeinput();
//       gm.correctnumber();

while(true){
            gm.takeinput();      // user guess karega
            gm.setGuesses(gm.getGuesses() + 1);   // guess increase
            gm.correctnumber();  // check karega

//  If computer input == user input .

            if(gm.getcomp() == gm.user_input){
                System.out.println("You guessed the number in " + gm.getGuesses() + " guesses.");
       System.out.println("Your Score is : " + gm.count_score());
       gm.score_percent();
                
                break;
            }


        }
    }

    }
