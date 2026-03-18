class practicesetthree{
    public static void main (String[] args){
        // Question 1
       String name = "Pulkit Dhiman";
       name = name.toLowerCase();
       System.out.println(name); 

    // Question 2
    String text = " He is a good boy !";
    text = text.replace(" " , "_");
    System.out.println(text);

    // Qyestion 3
    String letter = "Dear <|name|>, Thanks a lot!";
    letter = letter.replace("<|name|>", "Manvi");
    System.out.println(letter);

// Question 4
String mystring = "This string  contains  double and triple spaces ";
    System.out.println(mystring.indexOf("  "));
    System.out.println(mystring.indexOf("   "));
   
//    Question 5
String myletter = "Dear Harry ,\n\t This Java Course is Nice.\n\t Thanks";
    System.out.println(myletter);

    }
}