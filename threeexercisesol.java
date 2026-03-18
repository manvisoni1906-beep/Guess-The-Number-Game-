import java.util.Random;
import java.util.Scanner;
class game{
    int number;
    int inputnumber;
    int noofguesses;

void setnoofguesses(){
    this.noofguesses = noofguesses;
}


    int getnoofguesses(){
        return noofguesses;
    }

     game(){
Random rand = new Random();
this.number = rand.nextInt(100);
    }

    void takeuserinput(){
        System.out.println("Guess the number: ");
        Scanner sc = new Scanner(System.in);
inputnumber = sc.nextInt();
    }

    boolean iscorrectnumber(){
    noofguesses++;

    if(inputnumber==number){
        System.out.format("Yes you guessed it right, it was %d\nYou guessed it in %d attempts",number,noofguesses);
        return true;  
    }

    else if(inputnumber<number){
        System.out.println("Too Low..");
    }

    else if(inputnumber>number){
        System.out.println("Too High..");
    }

    return false;
}
}

class threeexercisesol{
    public static void main(String[] args){
game g = new game();
boolean b = false ;
while(!b){
g.takeuserinput();
  b = g.iscorrectnumber();
    }
}
}
    