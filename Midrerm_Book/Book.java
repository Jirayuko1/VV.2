package Midrerm_Book;
public class Book {
    private String title;
    private String author;
    private int year;
    
    public Book(String title,String author,int year){
        this.title=title;
        this.author=author;
        this.year=year;
    }
     public void read(){
         System.out.println("Reading book...");
     }
     public void showInfo(){
         System.out.println("Title : " + title);
         System.out.println("Author : " + author);
         System.out.println("Year : " + year);
     }
}
