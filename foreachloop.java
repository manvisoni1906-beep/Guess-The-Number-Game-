class foreachloop{
    public static void main(String[] args){
int [] marks = {98,45,78,97,54};
// float[] marks = {98.5f, 45.5f, 78.5f, 97.5f, 54.5f};
//  It is used to find out the length of array
System.out.println("The length of the array is : " + marks.length);

// Displaying the Array[Naive way]
System.out.println("Printing using naive way :");
System.out.println(marks[3]);
       System.out.println(marks[1]); 
      System.out.println (marks[2]); 
       System.out.println(marks[3]);
       System.out.println(marks[4] );

// String[] students = {"Manvi", "Pulkit", " Bhumika", "Parth" };
// System.out.println(students[1]);
// System.out.println(students.length);

// Displaying the Array[For Loop]
System.out.println("Printing using for loop : ");
for(int i =0;i<marks.length;i++){
    System.out.println(marks[i]);// Array Traversal
}
 
//  Quick Quiz: Displaying the array in reverse order
System.out.println("Printing using for loop in reverse order  : ");
for(int i =marks.length-1;i>=0;i--){
    System.out.println(marks[i]);// Array Traversal
}

//  Displaying the array (For-each loop)
System.out.println("Printing using for each loop :");
//  It will gather all the elements from marks 
for(int element:marks){
        System.out.println(element);
}

    }
}