public class Circle extends Shape {
    private double radius=1.0;

    public Circle(){}
    public Circle(double radius){
        setRadius(radius);
    }
    public Circle(String color,boolean filled,double radius){
       super(color,filled);
       setRadius(radius);
    }
    public void setRadius(double radius){
        this.radius=radius;
    }
    public double getRadius(){
        return radius;
    }
    public double getArea(){
        return radius*radius*Math.PI;}
    public double getPerimeter(){
        return radius*Math.PI*2;}


public String toString(){
     return "A circle with radius = "+radius +", which is a subclass of "+super.toString();
    }
}
