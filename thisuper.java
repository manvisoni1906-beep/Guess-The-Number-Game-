class ekclass{
       int a ;
    //    Creating Method
       int returnone(){
return 1;
       }

// Creating a constructor 
       ekclass(int a){
        // a = v;
//    this. a = v;
   this.a = a;

}

    int getA(){
        return a;
    }
}

class doclass extends ekclass{
doclass(int c){
    super(c); // Call the constructor which have parameters
System.out.println ("I am a contructor");
}
}

class thisuper{
    public static void main (String[] args ){
  ekclass e = new ekclass(5);  
 
  doclass d = new doclass(5);
System.out.println(e.getA());
    }
}