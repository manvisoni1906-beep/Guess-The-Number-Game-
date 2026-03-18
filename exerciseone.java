import java.util.Scanner;
class exerciseone {

    public static void main (String[] args){
        System.out.println("Calculating marks of Cbse Result ");

    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the marks of subject 1 : ");
    int sub1 = sc.nextInt();

    System.out.println("Enter the marks of subject 2 : ");
    int sub2 = sc.nextInt();

    System.out.println("Enter the marks of subject 3 : ");
    int sub3 = sc.nextInt();

    System.out.println("Enter the marks of subject 4 : ");
    int sub4 = sc.nextInt();
    
    System.out.println("Enter the marks of subject 5 : ");
    int sub5 = sc.nextInt();

System.out.println("Enter the maximum total marks :");
int maxmarks = sc.nextInt();

    int total = sub1+sub2+sub3+sub4+sub5;

    double percent =(total*100.0)/maxmarks;
    System.out.println("Total marks are :" +total);
    System.out.println("Percentage = " +percent);
    }
}