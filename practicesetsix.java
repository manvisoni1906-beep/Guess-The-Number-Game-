class practicesetsix{
    public static void main(String[] args ){

        //  Practice Question1 
       /* float[] number = {45.5f, 89.7f , 67.7f, 78.6f, 90.7f};
       float sum =0;
        for(int i =0 ;i<number.length;i++){
            sum = sum + number[i];
            // System.out.println(sum);
        }
            System.out.println(" the value of sum is : " + sum); //It will give only final value of sum

        System.out.println("\n");

        //  Practice Question 2 

float[] number = {45.5f, 89.7f , 67.7f, 78.6f, 90.7f};
       float num=45.5f;
       boolean isInArray = false;
        for(float element : number){
            if(num==element){
isInArray = true;
break;
            }
        }
        if(isInArray){
            System.out.println("The value is present in the array ");
        }
        else{
            System.out.println("The value is not present in the array ");
            }

        }

        // Practice Question 3

float[] marks = {45.5f, 89.7f , 67.7f, 78.6f, 90.7f};
       float sum =0;
        for(float element : marks){
            sum = sum + element;
        }
        
            System.out.println(" the value of the average marks is  : " + sum/marks.length); //It will give only final value of sum


// Practice Question 4

//  Creating 2-D Array in java 
int[][] mat1 = { {1,2,3},
                 {4,5,6}};

int[][] mat2 = { {4,2,9},
                 {1,5,2}};

                 int[][] result = { {0,0,0},
                 {0,0,0}};

                 for(int i =0;i<mat1.length;i++){ // row no of times
                     for(int j =0;j<mat1[i].length;j++){ // column no of times 
System.out.format("Setting value for i = %d and j =%d\n" , i,j);
result[i][j] = mat1[i][j] + mat2[i][j];
                 }
                 }

                //   Printing the elements of a 2-D array

                 for(int i =0;i<mat1.length;i++){ // row no of times
                     for(int j =0;j<mat1[i].length;j++){ // column no of times 
System.out.print(result[i][j] + " ");
result[i][j] = mat1[i][j] + mat2[i][j];
                 }
                 System.out.println(""); // Prints a new line 
    }


    // Practice Question 5
    Swapping the array 
    `
// int[] arr = {1, 2, 3, 4, 5, 6};
int l = arr.length;
int temp;
int n = Math.floorDiv(l,2); // it ignores the decimal value
for(int i = 0; i<n;i++){
    //  Swap a[i] and a[l-1-i] 
    //   a  b   temp
    //  || |4|  |3|Swapping logic
temp = arr[i];
arr[i] = arr[l-i-1];
arr[l-i-1] = temp;
}
for(int element: arr){
    System.out.println(element); Swapped Elements 
}

//  Practice Question 6
int[] arr = {1, -2100, 3, 467, 5, 6,9};
// int max =0;
int max = Integer.MIN_VALUE;
for(int element : arr){
  if(element>max){
    max = element; update the value of maximum element
  }  
}
System.out.println("The value of the maximum element in this array is : " + max);


// Prcatice Question 7
int[] arr = {1, -2100, 3, 467, 5, 6,9};
int min = Integer.MAX_VALUE;
for(int element :arr){
    if(element<min){
        min = element;
    }
}
System.out.println("The value of the minimum element in this array is : " + min);
*/

// Practice Question 8
boolean isSorted =true;
int[] arr = {1, 2100, 3, 467, 5, 6,9};
for(int i =0;i<arr.length-1;i++){
    if(arr[i] > arr[i+1]){
    isSorted = false;
    break;
    }
}
    
if(isSorted){
    System.out.println("The array is sorted ");
}
else{
    System.out.println("The array is not sorted ");

}

}
}
