//  Problem Question 1

class cylinder{
    // Define properties 
private int radius ;
private int height;

// constructor 
cylinder(int rd , int ht){
radius =rd;
height = ht;
}
void setradius(int r){
   radius = r;
}

int getradius(){
    return radius ;
}

void setheight(int h){
height = h;
}

int getheight(){
    return height;
}

 double surface(){
//    return 2*3.142*radius*radius + 2*3.142*radius*height;
return 2*Math.PI*radius*radius + 2*Math.PI*radius*height;
}

double volume (){
    // return 3.14*radius*radius*height;
    return Math.PI*radius*radius*height;
}
}


class rectangle {
    private int length ;
   private  int breadth;

    rectangle(){
        length = 4;
        breadth=5;
    }

    rectangle (int length , int breadth ){
        this.length = length;
       this. breadth = breadth;
    }

    int getlength(){
        return length ;
    }

int getbreadth(){
        return breadth ;
    }

}


class sphere {
    private int radiuss ;
    
void setradiuss(int rd){
radiuss = rd;
}

int getradiuss(){
    return radiuss;
}
    double surface_sphere(){
return 4*Math.PI *radiuss *radiuss ;
    } 

    double volume_sphere(){
        return (4.0/3.0)*(Math.PI *(radiuss *radiuss*radiuss));
    }
}
class practiceconstructor{
    public static void main(String[] args){
        // Problem Question 1

     /*   
cylinder cl = new cylinder();
cl.setradius(9);
System.out.println("The radius is : "+cl.getradius());

cl.setheight(12);
System.out.println("The height is : "+cl.getheight());
// Problem Question 2
System.out.println("The surface of the cylinder is : "+cl.surface());
System.out.println("The surface of the cylinder is : "+cl.surface());
System.out.println("The volume of the cylinder is : "+cl.volume());


// Problem Question 3
cylinder cl = new cylinder(12,9);
System.out.println("The radius is : "+cl.getradius());
System.out.println("The height is : "+cl.getheight());
System.out.println("The surface of the cylinder is : "+cl.surface());
System.out.println("The volume of the cylinder is : "+cl.volume());

*/

// Problem Question 4
// rectangle rec = new rectangle(12,32);
// System.out.println(rec.getlength());
// System.out.println(rec.getbreadth());

// Problem Question 5
sphere sp = new sphere();
sp.setradiuss(15);
System.out.println(sp.getradiuss());
System.out.println("The surface of sphere is: "+ sp.surface_sphere());
System.out.println("The volume of sphere is: "+ sp.volume_sphere());
    }
}