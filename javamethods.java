class javamethods{
    // static int logic( int x, int y){ // The Copy Of a and b is made in this fn

    //  Function definition and function declaration
    int logic( int x, int y){ // The Copy Of a and b is made in this function

        int z;
        if(x>y){
            z = x+y;
        }
        else{
            z = (x+y)*5;
        }
        return z;
    }
    //  static method se static method ko hi call kar sakte hai!

    public static void main (String[] args){
        //  If we are calculating average of a number of pair 5 times,
        //  we can use methods to avoid repeating the logic  DRY -> Do Not Repeat Yourself

        int a = 5;
        int b =7;
        
        //  We can call only static method directly without making any object
        // c = logic(a,b); // Method Calling 60

//  Second method to create an object when function is not static

javamethods obj = new javamethods();
int c = obj.logic(a,b);
        int a1 = 2;
        int b1 = 1;
        // int c1 = logic(a1,b1);
        int c1;
        c1 = obj.logic(a1,b1);
        System.out.println(c);
        System.out.println(c1);

    }
}