class base1{
    public int x;

    void setx(int x){
this.x = x;
    }

    int getx(){
        return x;
    }

    base1(){
        System.out.println("I am a constructor! ");
    }

   base1(int a){
        System.out.println("I am an overloaded constructor with the value of a as: "+a);
    } 
}

class derived1 extends base1{
int y ;
void sety(int y){
        this.y = y;
    }

    int gety(){
        return y;
    }

    derived1(){
        // super(3);// when we want to execute the overloaded contructor of base class so we use super keyword 
        System.out.println("I am a derived class constructor! ");

    }

    derived1(int a, int b){
        super(a);// It means ki super class ke constructor ko call kro a value wale 
        System.out.println("I am an derived class overloaded constructor with the value of b as: "+b);

    }



}

class childOfderived extends derived1{
    childOfderived(){
        System.out.println("I am a child of derived class constructor!");

    }

    childOfderived(int a , int b , int c){
        super(b,c);
        System.out.println("I am an  overloaded constructor of derived with the value of c as: "+c);

    }
}

class constructinheritance{
    public static void main(String[] args ){
        // Creating an object of base class 
       
        // base1 b = new base1();

        // Creating an object of derived class 
// derived1 d = new derived1 ();

// derived1 d = new derived1(14,9);
childOfderived child = new childOfderived();

// childOfderived child = new childOfderived(77,78,67);
    }
}