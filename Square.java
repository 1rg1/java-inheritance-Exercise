public class Square extends Rectangle {

    public Square (){}
    public Square (double side){
        super(side,side);
    }
    public Square (double side, String color ,boolean filled){
        super(color,filled,side,side);
    }
    //get
    public void setSide(double side){
     setLength(side);
     setWidth(side);
    }
    //set
    public double getSide(){
        return getWidth();
    }

    public String toString(){
        return "A square with side = "+getSide()+", which is a subclass of "+super.toString();
        }
}
