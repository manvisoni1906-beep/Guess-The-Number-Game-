interface camera2{
void takesnap();
void recordvideo();

private void greet(){
    System.out.println("Good Morning");
}

default void record4kvideo(){
    greet();
    System.out.println("Recording In 4K...");
}
}

interface wifi2{
    String[] getnetworks();
    void coonecttonetwork(String network);
}

class mycellphone2 {
void callnumber(int phonenumber){
    System.out.println("Calling"+phonenumber);
}

void pickcall(){
    System.out.println("Connecting... ");
}
}

class mysmartphone2 extends mycellphone2 implements wifi2 , camera2{
public void takesnap(){
    System.out.println("Taking Snap");
}

public void recordvideo(){
    System.out.println("Recording video..");
}

public String[] getnetworks(){
    System.out.println("Getting List Of Networks");
    String[] networklist = {"Harry", "Manvi", "Pulkit2.4g",};
return networklist;
}
// We can override this method and if we override the method so this one method will run instead of default method.
// public void record4kvideo(){
//     System.out.println("Taking Snap And Recording In 4K...");
// }
public void coonecttonetwork(String network){
    System.out.println("Connecting To "+network);
}
public void samplemeth(){
    System.out.println("meth");
}

}

class polymorphism_interfaces{
    public static void main(String[] args){
        // For example - agr apke dost ne apse kaha hai camera dio bhai, to ap usse aona smartohone pakdaoge or kahoge ye le bhai camera 
        // or agr wo kuch or jaise media player ya gps ya whatsapp dekhne lhe to apko blkl acha n lgega na ap aisa chahoge to aise hi hum inn fns me krte h

     camera2 cam1 = new mysmartphone2();// This is a smartphone but, use this as a camera 
    //  cam1.getnetworks(); --> throws an error
    cam1.record4kvideo();
    cam1.takesnap();
    // cam1.samplemeth(); --> throws an error 

    mysmartphone2 s = new mysmartphone2();
    s.samplemeth();
    s.recordvideo();
    s.getnetworks();
    s.callnumber(79888);
    }
}
