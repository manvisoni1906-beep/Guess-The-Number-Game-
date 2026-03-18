import java.util.Scanner;
class leapyear {
    public static void main (String[] args){
        System.out.println("Please enter the year : ");
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();

if(year % 4 == 0 && year % 100 !=0 || year % 400 == 0){
    System.out.println( "Yes , " + year + " " + "it is a leap year " );
}
else {
    System.out.println( "No , " + year + " " + " it is not a leap year " );

}
    }
}