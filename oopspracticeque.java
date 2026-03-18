//  Problem Question1 
/*
class Employee{

int salary;
String name;

int getsalary(){
    return salary;
}
String getname(){
    return name;
}

void setname(String n){
name = n;
}

}

// Problem Question 2

class cellphone {
    void ring(){
        System.out.println("Ringing...");
    }

    void vibrate(){
        System.out.println("Vibrating...");
    }

void callfriend(){
    System.out.println("Calling Pulkit Dhiman...");
}
}
*/

// Problem Question3

// class square{
//     int side ;
//     int area(){
//         return side*side;
//     }

//     int perimeter(){
// return 4*side;
//     }
// }

//  Problem Question 4

// class rectangle{
//     int l;
//     int b;

//     int area(){
// return l*b;
//     }

//     int perimeter(){
// return 2*(l+b);
//     }
// }

//  Problem Question 6 

class circle{
float r;

    double area(){
        return 3.14*(r*r);
    }

    double perimeter(){
        return 2*(3.14*r);
    }
}

//  Problem Question 5 

class Tommy{

    void hit(){
        System.out.println("Hitting the enemy...");
    }

    void fire(){
        System.out.println("Firing on the enemy...");
    }

    void run(){
        System.out.println("Running from the enemy...");
    }
}

class oopspracticeque{
    public static void main (String[] args){
        
        /*
        //Problem 1
        Employee Manvi_Soni = new Employee();

        Manvi_Soni.setname("Codewithmanvi");
        Manvi_Soni.salary = 233;
        
       System.out.println(Manvi_Soni.getname());
       System.out.println(Manvi_Soni.getsalary());

// Problem Question2 

cellphone vivo = new cellphone();

vivo.callfriend();
vivo.vibrate();
vivo.ring();



// problem Question 3

square sq = new square();
sq.side =3;
System.out.println(sq.area());
System.out.println(sq.perimeter());
*/

//  Problem Question 4
// rectangle rec = new rectangle();
// rec.l = 9;
// rec.b  =7;
// System.out.println(rec.area());

// System.out.println(rec.perimeter());

//  Problem Qustion 5

//  Problem Question 6
circle cr = new circle();
cr.r =6;
System.out.println(cr.area());
System.out.println(cr.perimeter());


// Problem Question 7
Tommy player1 = new Tommy();
player1.fire();
player1.run();
player1.hit();
    }
}