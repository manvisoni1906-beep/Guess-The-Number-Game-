class fivecode{
    public static void main (String[] args){

// Precedence & Associativity of Operator
// int a = 6*5-34/2;
/* 
highest precedence goes to * and /. They are then evaluated on the basis of left to right associativity 
6*5 = 30
30-34/2
30-17
=13 ans 
*/

// int b = 60/5-34*2;
/*
12-34*2
30-68
= -56 ans 
left to right associativity
*/
// System.out.println(a);
// System.out.println(b);
 

//  Quick Quiz
int x = 6;
int y = 1;
int p = x * y/2;
System.out.println(p);

int b = 1;
int a = 5;
int c = 4;
int k = b*b - (4*a*c)/(2*a);
System.out.println(k);

int v = 3;
int u = 9;
int t = (v*v) - (u*u);
System.out.println(t);
    

    int h = 7;
    int r = 6;
    int d = 1;
    int f = (h*r)-d ; 
    System.out.println(f);
    }
}