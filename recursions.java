class recursions{
    static int factorial (int n){
        // factorial(0) = 1
        // Factorial (n) = n* n-1 *.....1
        // Factorial(5) = 5*4*3*2*1 =120
        // factorial (n) = n*factorial(n-1)

        if(n ==0 || n ==1){
return 1;
        }
else{
    return n *factorial(n-1);
}

    }

    static int factorial_iteration(int n ){
if(n==0||n==1){
    return 1;
}
else{
    int product =1;
    for(int i=1;i<=n;i++){
        product *= i;
    }
return product;
}
    }


    static int Fib(int n ){
        if(n==0 || n==1){
            return n;
                    }
        else{
            return Fib(n-1) + Fib(n-2);

        }
        
    
    }

    public static void main(String[] args){
        // A function in java can call itself
int x =4;
System.out.println("The value of factorial is : "+factorial(x));
System.out.println("The value of factorial is : "+factorial_iteration(x));

//  Fibonacci series 
System.out.println("The value of fibonacci series is : "+ Fib(5));

    }
}