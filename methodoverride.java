// If the child class implements the same method present in the parent class again, it is known as method overriding...
// Overriding means redifining methods of super class..
class A{
    int a ;
    int pulkit(){
        return 4;
    }

    void meth2(){
        System.out.println("I am method 2 of class A ");
    }
}

class B extends A{
    // Overriding the method 
    // The implementation of method 2 is different in both classes.
    // It means ki ki b class bhi apna ek meth2 naam se method bnaye pr apni koi implementation kre!

    @Override // It will indicate whether the method is actually overriding or not.
    //  If it is not oevrriding then it will throw an error. and we get to know about it.

    void meth2(){
        System.out.println("I am method 2 of class B ");
    }

    void meth3(){
        System.out.println("I am method 3 of class B ");

    }

}

class methodoverride{
    public static void main(String[] args){
 A a = new A();
 a.meth2();

 B b = new B();
 b.meth2();

    }
}