class eightcode{
    public static void main (String[] args ){
        // We can write string in these two various type
         String name = "Manvi";
        System.out.println(name);

        // String a = new String("Pulkit Soni");// It is just like a scanner class here string is a class and a is its 
        // object and new is the new string function
        
//         int value = name.length();
//         System.out.println(value);
// // Change the value into the lower case
//         String lstring = name.toLowerCase();
//         System.out.println(lstring);

//         // Change the string into upper case
// String ustring = name.toUpperCase();
//         System.out.println(ustring);

// // removes the extra space in the string
// String nonTrimmedstring = "      Manvi    ";
// String trimemd = nonTrimmedstring.trim();
// System.out.println(trimemd);// removes the extra space
// System.out.println(nonTrimmedstring);

// Substring() is the method which starts value from the given index to the end of the string 
System.out.println(name.substring(03));
System.out.println(name.substring(0));// returns total string from the starting index 0

System.out.println(name.substring(1,4));// it takes one less value from the end of the string
System.out.println(name.substring(1,5));

//  replace method is used to replace a char from one to another like from r to p

System.out.println(name.replace('M','j'));// it replaced m from j
System.out.println(name.replace("anv","arr") );
System.out.println(name.replace("a","aa"));

//  name.startwith("Ma") is used to check whether the string is started with ma or not and it gives answer in boolean expression
System.out.println(name.startsWith("Ma"));

// endsWith("vi") is used to check whether the string is ended with these words in string
System.out.println(name.endsWith("vi"));

// it is used to check the character at the specific location 
System.out.println(name.charAt(2));

//  it is used tob check the index number of a specific character and its index 
System.out.println(name.indexOf("nv"));
String modifiedname = "Harryrry";
// it means search it from position 4
System.out.println(modifiedname.indexOf("rry",4));
System.out.println(modifiedname.indexOf("yrry",4));
System.out.println(modifiedname.indexOf("rry56687868"));// it retuns -1 because it is not able to find it

//  it will indicate the last index of the string
System.out.println(modifiedname.lastIndexOf("rry"));
System.out.println(modifiedname.lastIndexOf("rry",4));

System.out.println(name.equals("Manvi"));
System.out.println(name.equals("manvi"));

System.out.println(name.equalsIgnoreCase("manvi"));

// Escape sequence characters

System.out.println("I am a escape sequence \" double quotes");
System.out.println("I am a escape sequence \n double quotes");
System.out.println("I am a escape sequence \t double quotes");

     }
 }