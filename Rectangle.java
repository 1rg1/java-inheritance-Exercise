public class Rectangle extends Shape{
    private double width=1.0;
    private double length=1.0;

    public Rectangle(){}
    public Rectangle(double width, double length){
        setWidth(width);
        setLength(length);
    }
    public Rectangle(String color,boolean filled,double width, double length){
        super(color,filled);
        setWidth(width);
        setLength(length);
    }
    //setter
    public void setWidth(double width){
        this.width=width;
    }
    public void setLength(double length){
        this.length=length;
    }
    public double getWidth(){
        return width;
    }
    public double getLength(){
        return length;
    }
    public double getArea(){
        return width*length;}
    public double getPerimeter(){
        return (width+length)*2;}

    public String toString(){
        return "A rectangle with width = "+width +" and length = "
                +length+", which is a subclass of "+super.toString();
        }

}
