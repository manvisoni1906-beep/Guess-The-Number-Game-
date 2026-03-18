// Inheritance is used to borrow the properties and methods from an existing class.
class base{
    int x;
    void setx(int x){
        System.out.println("I am in base and setting x now ");
        this.x = x;
    }

    int getx(){
        return x;
    }

   void printme(){
        System.out.println("I am a constructor!");
    }
}

class Derived extends base{
  int y;
    void sety(int y){
        this.y = y;
    }

    int gety(){
        return y;
    }
    
}

class animals {
   String color ;
   String animal_name;

   void setcolor(String color){
    System.out.println("Setting the voice of the animals: ");
    this.color = color ;
   }

   String getcolor(){
    return color;
   }

void setname(String animal_name ){
    System.out.println("Setting the animal name: ");
    this.animal_name = animal_name ;
}

String getname(){
    return animal_name ;
}

}

//  Creating derived class of animals 
class dog extends animals{
    String voice ;
   void  setvoice(String voice){
    System.out.println("Setting the dog voice: ");
    this.voice = voice ;
   }

   String getvoice(){
    return voice ;
   }
}

class inheritance{
public static void main(String[] args){

// Creating an object of base class 
base b= new base();
b.setx(4);
System.out.println(b.getx());

//  Creating an object of derived class
Derived d = new Derived();
d.setx(43);
System.out.println(d.getx());
d.sety(35);
System.out.println(d.gety());

// Creating an object of base class (animals )
animals an = new animals();
an.setcolor("The color of the animal is : "+"White");
System.out.println(an.getcolor());

an.setname("The name of the animal is: "+"Kitty");
System.out.println(an.getname());


// Creating an object of the derived class 
dog dg = new dog();
dg.setvoice("The voice of the dog is : "+"Bark");
System.out.println(dg.getvoice());

dg.setcolor("The color of the dog is: "+"Brown");
System.out.println(dg.getcolor());

}
}