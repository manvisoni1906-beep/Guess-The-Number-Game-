class arrays{
    public static void main(String[] args){
        // classroom of 500 students - You have to store marks of these 500 students 
        // You have two options :
        // 1. create 500 variables 
        // 2 Use arrays (recommended)

        //  Array is tye collection of similar type of data

    //  There are three types to create an array in Java:

//  declaration and then memory allocation
    //   int[] marks; declaration
// marks = new int[5];

//  2.declaration and memory allocation
        // int [] marks = new int[5] ; // allocating memory for 5 students 

        //  accesing elements in array is faster 

//  setting the values
        // marks[0] = 100;
        // marks[1] = 60;
        // marks[2] = 90;
        // marks[3] = 68;
        // marks[4] = 98;
        // We can overwrite the marks 
        // marks[4] = 96;

//  3.declaration and memory allocation and initialization together
int [] marks = {98,45,78,97,54};

// marks [5] =89; throws an error
System.out.println(marks[4]);// accessing the value 

    }
}