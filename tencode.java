class tencode{
    public static void main (String[] args){
            System.out.println("For Logical AND...");
        boolean a = true;
        boolean b = true;
        boolean c = false;
        // boolean c = true;
        if(a && b && c){
            System.out.println("Y");

        }
        else{
            System.out.println("N");
        }
            System.out.println("For Logical OR...");
        boolean a1 = true;
        boolean b1 = false;
        if(a1 || b1){
            System.out.println("Y");

        }
        else{
            System.out.println("N");
        }
        System.out.println("For Logical Not...");// it is also known as inverter 

        //  It changes the value of the variable
            System.out.println("Not(a1) is ");
            System.out.println(!a1);

            System.out.println("Not (b1) is");
            System.out.println(!b1);

    }
}