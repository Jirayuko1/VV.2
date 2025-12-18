package OOP_1;
public class Rectangle implements Shape {
    int width ;
    int height;

    public Rectangle(int width,int height){
        this.width = width;
        this.height = height;
                
    }
    
    @Override
    public void calculateArea() {
     if(width <=0 || height <=0){
            System.out.println("Invalid dimensions");
     }else{
            System.out.println("result : " + width * height);
    }
}


    @Override
    public void setArea() {
    
    }
    
}

