class practicemethods{
    //  Problem 1
    static void multiplication(int n){
        for(int i =1;i<=10;i++){
            int result = i*n;
            System.out.println(  n + "* " + i + " = " + result);
        }
    }

// Problem 2
    static void pattern(int x){
for(int i = 0 ;i<x;i++){
    for(int j =0;j<i+1;j++){
        System.out.print(" * ");
    }
    System.out.println(" ");
}
    }

    // Problem 3

// sum(n) = sum(n-1) +n
// sum(3) = 3+  sum(2)
// sum(3) = 3 + 2 + sum(1)
// sum(3) = 3 + 2 + 1

    static int sum(int y ){
        if(y==1){
            return 1; // base condition
        }
        else{
            return y + sum(y-1);
        }
    }

// Problem 5
    static void pattern_2(int z){
        for(int i = z;i>0;i--){
            for(int j = i ;j>0 ;j--){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

// Problem 6
    static int fib(int s){
       /* if(s==1){
            return 0;
        }
        else if(s==2){
            return 1;
        }
        */
       if(s==1||s==2){
        return s-1;
       }
        else{
            return fib(s-1) +fib(s-2);
        }
    }

//  Problem 7
    static double average (int... arr){
        int calc = 0;
        for(int u :arr){
            calc += u;
        }
return (double) calc / arr.length;
    }

//  Problem 8
static void pattern_1(int l){
    if(l>0){
        pattern_1(l-1);
        for(int i =0 ;i<l;i++){
            System.out.print("*");
        }
        System.out.println();
    }
}

//  Problem 9

static float celcius(float cel) {
float temp = (cel*1.8f)+32;
return temp;
}

// Problem 10 
static int sum_1(int... array){
    int sum1 = 0;
    for(int element:array){
        sum1 += element;
    }
    return sum1;
}


// Problem 7
static void pattern_3(int p){
    if(p>0){
        
        for(int i =0 ;i<p;i++){
            System.out.print("*");
        }
        System.out.println();

        pattern_3(p-1);
    }

}


// Main method starts 
    public static void main (String[] args){
        //  Problem question 1
int a =9;
 multiplication(a); // calling the function 

//   Problem Question 2
int b = 9;
System.out.println("The pattern is : ");
pattern(b);

//  Problem Question 3
int c = sum(3);
System.out.println("The sum of the first natural numbers are : " + c );

//  Problem Question 4
pattern_2(4);

// Problem Question 5

// fibonacci series - 0,1,1,2,3,5,8,13,21,34...
//  element at index n is mention then we use indexing from 0
// and when n th term is mentioned in the condition then we take 1 as our index 
//  when nothing is mentioned or index is mentioned at 1 then we start from 1

System.out.println("The fibonacci of s is : " +fib(3));


//  Problem 6 
System.out.println("The average of the numbers are : " + average(3,5,6,8,9));


//  Problem Question 8
System.out.println("The star method by using recursive function : ");
pattern_1(3);

//  Problem Question 9
System.out.println("Converting celcius into fahrenheit : "+celcius(8));

// Problem question 10 

System.out.println("The sum of the given numbers are : "+ sum_1(4,5));

// Problem Question 7
System.out.println("The pattern using recusrsion function : ");
pattern_3(4);
    }
}