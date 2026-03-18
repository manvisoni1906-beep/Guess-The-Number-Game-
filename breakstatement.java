class breakstatement{
    public static void main(String[] args){
        //  BREAK AND CONTINUE USING LOOPS! 
//         for(int i =0;i<5;i++){
//             if(i==2){
//             System.out.println("Ending the Loop! ");
//             // break;
// continue;
//             }
//              System.out.println(i);
//             System.out.println("Java is great! ");
//         }
int i = 0;
while(i<5){
            // System.out.println(i);
            // System.out.println("Java is great! ");
        
            if(i==2){
            System.out.println("Ending the Loop! ");
// break;
i++;
continue;
            }
System.out.println(i);
            System.out.println("Java is great! ");
            i++;
}

     System.out.println("Loop ends here! ");

           
    }
     
}
