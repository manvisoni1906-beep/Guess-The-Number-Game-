class Phone {

    void showtime(){
        System.out.println("Time is 8 a.m.");
    }
    void on (){
        System.out.println("Turning on Phone...");
    }

    
}

class Smartphone extends Phone{
    @Override
    void on (){
        System.out.println("Turning on SmartPhone...");
    }

    void music(){
        System.out.println("Playing music...");
    }

}
class dynamicmethod{
    public static void main(String[] args){
// Phone obj = new Phone();
// Smartphone smobj = new Smartphone();
// obj.name();

// The super class object can be equal to the object of the sub class . 
// But the sub class object cannnot be equal to super class object.


// Object creation at runtime
// mtlb objct tab create hoga jab jab humara program run kar rha hoga...\

Phone obj = new Smartphone();
// Smartphone obj2 = new Phone(); Not Allowed;
// It will run the function of smartphone class becsuse phone is only reference but the object is made of smartphone class.

// We can call only thosa objects or methods who are present in super class  
obj.on();
obj.showtime();

// obj.music(); Not Allowed

    }
}