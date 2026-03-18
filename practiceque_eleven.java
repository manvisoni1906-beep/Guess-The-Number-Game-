//  Problem Question1 
/*
abstract class pen{
    abstract void write();
    abstract void refill();
}

//  Practice Question2
class Fountain_pen extends pen{
    void changenib(){
        System.out.println("Changing The Nib Of The Pen!");
    }
    void write(){
        System.out.println("Writing...");
    }
    void refill(){
        System.out.println("Refilling the pen");
    }
}
*/

//  Practice Question3 
interface basicanimal{
    void eat();
    void sleep();
}

class monkey{
    void jump(){
        System.out.println("Jumping...");
    }
    void bite(){
        System.out.println("Biting...");
    }
}

class humans extends monkey implements basicanimal{
    void speak(){
        System.out.println("Hello Sir!");
    }
public void eat(){
    System.out.println("Eating the food...");
}
public void sleep(){
    System.out.println("Sleeping..");
}
}

//  Practice Question4 

abstract class telephone{
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
}

class smartphones extends telephone{
void ring(){
    System.out.println("Ringing...");
}
void lift(){
    System.out.println("Lifting the call...");
}
void disconnect(){
    System.out.println("The call get disconnects...");
}
}

// Practice Question6

interface tvremote{
    void change_channel();
    void increase_sound();
    void decrease_sound();
}

interface smarttvremote extends tvremote{
void open_youtube();
void open_netflix();
}

// Problem Question7
class tv implements tvremote{
public void change_channel(){
    System.out.println("Changing the channel...");
}
public void increase_sound(){
    System.out.println("Increasing the sound...");
}
public void decrease_sound(){
    System.out.println("Decreasing the sound");
}

}

class practiceque_eleven{
    public static void main(String[] args){
        // Problem Question2

        /*
Fountain_pen fn = new Fountain_pen();
fn.changenib();
fn.write();
fn.refill();
*/

// Problem Question3 
humans h = new humans();
h.speak();
h.eat();
h.sleep();
h.jump();
h.bite();

// Practice Question4
System.out.println("Practice Question4");
telephone t = new smartphones();
t.ring();
t.disconnect();

//  practice Question5 
System.out.println("Practice Question5");
monkey m1 = new humans();
m1.jump();
// m1.speak(); --> Cannot use speak because the reference is monkey which does not have speak method..

// Problem Question7
System.out.println("Practice Question7");
tv t1 = new tv();
t1.change_channel();
t1.increase_sound();
t1.decrease_sound();
    }
}