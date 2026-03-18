// class Myemployee{
//     private int id ;
//     private String name;

//     String getname(){
//         return name;
//     }

//     void setName(String n){
//         this.name = n;
//     }
//     int getId(){
//         return id;
//     }
//     void setId(int i){
//         this.id = i;
//     }
// }
class getters{
    public static void main (String[] args){

// Myemployee manvi = new Myemployee();
//  Throws an error due to access modifier 
// manvi.id =45;
// manvi.name="Codewithmanvi";

manvi.setName("CodeWithManvi");
System.out.println(manvi.getname());

manvi.setId(235);
System.out.println(manvi.getId());

    }
}