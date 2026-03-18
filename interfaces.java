interface bicycle{
    int a =45;
    void applybreak(int decrement);
    void speedup(int increment);
}

interface Hornbicyle{
    // int x = 45;
     void blowhornk3g();
    void blowhornmhnv();
}

class avoncycle implements bicycle, Hornbicyle {
    int x =45;// we cam override it and it will print the value we mentioned in class 
    void blowhorn(){
        System.out.println("Pee Pee Poo Poo. ");
    }
    public void applybreak(int decrement){
        System.out.println("Applying Break");

    }

    public void speedup(int increment){
        System.out.println("Applying Speedup");

    }
public void blowhornk3g(){
    System.out.println("Kabhi khushi Kabhi Gum pee pee pee");
}
   public void blowhornmhn(){
        System.out.println("Mai Hoon Na Poo Poo Poo");
    }

}

class interfaces{
    public static void main (String[] args){
avoncycle ac = new avoncycle();
ac.applybreak(2);
ac.speedup(3);
ac.blowhorn();
ac.blowhornk3g();
ac.blowhornmhn();

// You can create properties in Interfaces
System.out.println(ac.a);

// You cannot modify the properties in Interfaces as they are final
// ac.a=454;

    }
}