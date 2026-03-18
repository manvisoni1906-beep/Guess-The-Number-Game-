class methodoverload{
    //  Static means it will be shared by all the objects of the class 
    // so we can directly call it without making the object of the class
    static void telljoke(){
System.out.println("I invented a new word!\n" + 
"Plagiarism!");
        }
        static void change(int a){
            a=98;
        }

        static void change1(int[] arr){
            arr[0]=98;
        }

        static void foo(){
            System.out.println("Good Morning Bro!");
        }

        static void foo(int a){// Paramaters
            System.out.println("Good Morning " +a +" Bro!");

        }

static void foo(int a, int b ){// Paramaters
            System.out.println("Good Morning " +a +" Bro!");
            System.out.println("Good Morning " +b +" Bro!");

        }


    public static void main(String[] args){
        //  telljoke();// calling function
        //   Case 1: Changing the integer
        //   int x =45;
        //   change(x);
        //   System.out.println("The value of x after running change is: " + x);

        //  Case 2 : Changing the array
//           int[] marks ={82,53,7,89,90,78};
// change1(marks);
//           System.out.println("The value of marks after running change is: " + marks[0]);


// Method Overloading 
foo();
foo(300);// Arguments are actual!
foo(30,40);
    }
}