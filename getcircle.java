class Circles{

    private int radius ;
    private float perimeter;
    private float area;

void setradius(int r){
radius = r;
}

int getradius(){
    return radius;
}

void checkarea(float a){
    area = 3.14f*radius*radius ;
if(area == a){
   System.out.println("Correct Area..");
}
else {
   System.out.println("Incorrect Area..");

}
}


void checkperimeter(float p){
perimeter = 2*(3.14f*radius);
if (perimeter == p){
   System.out.println("Correct Perimeter..");

}
else {
   System.out.println("Incorrect Perimeter..");

}
}
}

class getcircle{
    public static void main (String[] args){
Circles c = new Circles();

c.setradius(3);
System.out.println(c.getradius());

c.checkarea(28.26f);
c.checkperimeter(18.84f);
    }
}