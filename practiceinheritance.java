/*
// Problem 1
class circle{
public int radius;

// double area()
 void area(){ // kyuki ye chiz double me evaluate hogi...
    System.out.println(Math.PI*this.radius *this.radius);
// return Math.PI*this.radius *this.radius;
}

// We made constructor to pass the value of the radius 
circle(int r){
    System.out.println("I am a circle parameterized constructor.. ");
    this.radius=r;
}

circle(){
    System.out.println("I am a non param constructor of circle class");
}

}

class cylinder extends circle{
    public int height ;

// double volume()
void volume(){
    System.out.println(Math.PI*this.radius*this.radius*height);
// return Math.PI*this.radius*this.radius*height;
}

cylinder(int r , int h){
 super(r); // it will execute the default constructor of super class if we do not write super keyword
System.out.println("I am cylinder parameterized constructor..");
this.height = h; // setting the height..
}

}

*/


// Problem 2

class rectangle{
    public int length ;
    public int breadth;
public int height ;

// double area()
    void area(){
        System.out.println("The area of rectangle is : "+ length*breadth);
        // return length*breadth;
    }

// double volume()
void volume() {
        System.out.println("The volume of rectangle is : "+ length*breadth*height);

    // return length*breadth*height;
}

rectangle(){
    System.out.println("It is a non-parameterized constructor of class rectangle..");
}

rectangle(int l,int b , int h){
    System.out.println("It is a parameterized constructor of class rectangle..");
    this.length = l;
    this.breadth = b;
    this.height = h;
}

void setvalues(){
this.length = length;
    this.breadth = breadth;
    this.height = height;
}

int getvalues(){
    return length* breadth*height;
}
}

class cuboid extends rectangle{
    
// double area(){
 void area(){
        System.out.println("The area of cuboid is : "+  2*((length*breadth)+(breadth*height)+(length*height)));

    // return 2*((length*breadth)+(breadth*height)+(length*height));
}

// double volume()
void volume(){
        System.out.println("The volume of cuboid is : "+ length*breadth*height);

    // return length*breadth*height;
}

cuboid(int l , int b , int h){
super(l,b,h);
System.out.println("It is a parameterized consructor of class cuboid..");
}

}

class practiceinheritance{
    public static void main(String[] args){

// Problem 1 

// circle obj = new circle(12);
// cylinder obj2 = new cylinder(12,4);
// obj.area();
// obj2.area();
// obj2.volume();

// Problem Question 2

rectangle rec = new rectangle(34,56,78);
cuboid cb = new cuboid(56,78,90);
rec.area();
rec.volume();

cb.area();
cb.volume();

// Problem Question 3

// solved: create methods fo area and volume in 1.

// Problem Question 4
// solved - craete methods for area and volume in 2 . Also create getters and setters .

// problem 5

// simple ->
// Base ->derived 1 -> derived2 
    }
}