interface camera{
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

interface wifi{
    String[] getnetworks();
    void coonecttonetwork(String network);
}

class mycellphone {
void callnumber(int phonenumber){
    System.out.println("Calling"+phonenumber);
}

void pickcall(){
    System.out.println("Connecting... ");
}
}

class mysmartphone extends mycellphone implements wifi , camera{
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
}

class defaultmethods{
    public static void main(String[] args){
mysmartphone ms = new mysmartphone();
ms.record4kvideo();
// ms.greet(); throws an error..
String[] arr = ms.getnetworks();
for (String item : arr){
    System.out.println(item);
}

    }
}