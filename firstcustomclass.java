// Custom Class
class Employee1{
    int id;
    String name;
    int salary;
    void printdetails(){ // Method
        System.out.println("My id is "+id);
        System.out.println("and my name is "+name);

    }

    int getsalary(){
        System.out.println(name + "Salary is: " + salary);
        return salary;
    }
}

//  only one public access specifier is allowed in one class or say code
class firstcustomclass{
    public static void main(String[] args){
        System.out.println("This is our custom class! ");
Employee1 Manvi = new Employee1();// Instantiating a new Employee object
Employee1 Pulkit = new Employee1();// Instantiating a new Employee object

//  Setting Attributes for Manvi
Manvi.id = 12;
Manvi.name = "CodeWithManvi";
Manvi.salary = 34;

//  Setting Attributes for Pulkit
Pulkit.id =13;
Pulkit.name = "CodeWithPulkit";
Pulkit.salary = 60;

//  Printing the Attributes 
Manvi.printdetails();
  Manvi.getsalary();
        // System.out.println(Manvi.id);
        // System.out.println(Manvi.name);
Pulkit.printdetails();
Pulkit.getsalary();

    }
}