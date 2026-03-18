class MyMainemployee{
    private int id ;
    private String name;
private float salary;

MyMainemployee(){
    id =45;
    name = "Your-Name-Here";
}

MyMainemployee(String myname , int myId){
    id =myId;
    name = myname;
   
}

MyMainemployee(String myname ){
   id =1;
    name = myname;
}



 
MyMainemployee(float sal){
    salary = sal;
}

float getsalary(){
   return salary;

}

    String getname(){
        return name return salary;
    }

    void setName(String n){
        this.name = n;
    }
    int getId(){
        return id;
    }
    void setId(int i){
        this.id = i;
    }
}


class constructors {
    public static void main(String[] args){
        MyMainemployee manvi = new MyMainemployee("ProgrammingWithDhiman",34);
        // MyMainemployee manvi = new MyMainemployee();
        MyMainemployee manvi = new MyMainemployee(10000f);


        // manvi.setName("Manvi Soni");
        // System.out.println(manvi.getname());
        // manvi.setId(234);

        System.out.println(manvi.getname());
        System.out.println(manvi.getId());
        
        // System.out.println(manvi.getsalary());

    }
}