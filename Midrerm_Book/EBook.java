package Midrerm_Book;
public class EBook extends Book{
    private double fileSize;
    private String format;
    
    public EBook (String title,String author,int year,double fileSize,String format){
        super(title,author,year);
        this.fileSize=fileSize;
        this.format=format;
    }
    
    public void checkSize(){
        if(fileSize > 50){
            System.out.println("This eBook is large.");
        }else{
            System.out.println("This eBook is a standard size.");
        }
        }
    @Override
     public void read(){
         System.out.println("Opening digital book in format: " + format);
     }
        
    }

