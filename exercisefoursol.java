class library1{
String[] books ;
int no_of_books;

    library1(){
        this.books = new String[100];
this.no_of_books = 0;
    }

void addbook(String book){
    //  If 0 index is free then ,it will place the book at 0 index.
    this.books[no_of_books] = book;
    no_of_books++;
    System.out.println(book+" Has been added!");
}

void showavailablebooks(){
    System.out.println("Available books are:");
    for(String book:this.books){
        if(book == null){
            continue;
        }
        System.out.println("*"+ book);
    }
}

void issuebook(String book){

    for(int i =0;i<this.books.length;i++){
        if(this.books[i].equals(book)){
          System.out.println("The book has been issued!");
          this.books[i] = null;
          return;
        }
    }
     System.out.println("This book does not exist");
}

void returnbook(String book){
// this.books[no_of_books] = book;
addbook(book);
}
}

class exercisefoursol{
    public static void main(String[] args){
library1 central_library = new library1();
central_library.addbook("Think and grow rich");
central_library.addbook("C++");
central_library.addbook("Algorithm");
central_library.showavailablebooks();
central_library.issuebook("C++");
//central_library.issuebook("java");
central_library.showavailablebooks();
central_library.returnbook("C++");
central_library.showavailablebooks();


    }
}