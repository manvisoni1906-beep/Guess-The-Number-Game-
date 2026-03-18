abstract class parent2{
parent2(){
    System.out.println("I am constructor of base2!");
}

void sayhello(){
    System.out.println("Hello");

}

abstract void greet();
abstract void greet2();
}

// concrete class
class child2 extends parent2{
    void greet(){
    System.out.println("Good Morning!");

    }

    void greet2(){
    System.out.println("Good Afternoon!");
        
    }
}

abstract class child3 extends parent2{
    void th(){
    System.out.println("I am good");
    }
}

//  Ya to ek abstract class se dusri abstract class bna skte ho 
//  ya fr ek abstract class se ek concrete class bna skte ho..

// class child4 extends child2 {
//     void manvi(){
//     System.out.println("My name is manvi ");

//     }
// } It will run becaue we are extending this class from child class not from parent 
class abstractandmethods{
    public static void main (String[] args){
        // abstract - khayali pulaoo

// parent2 p = new parent2();// it is not be implement because it is an abstract class..
child2 ch = new child2();
// child3 c3 = new child3();--error
    }
}