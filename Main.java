//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

Shape s1 = new Shape();
Shape s2 = new Shape("red",false);

  System.out.println(s1);
  System.out.println(s2);
  s2.setColor("yellow");
  s2.setFilled(true);
  System.out.println(s2.getColor());
  System.out.println(s2.isFilled());

Circle c1 = new Circle();
Circle c2 = new Circle("red",true,5);
       c2.setRadius(10);
      System.out.println(c1);
      System.out.println(c2.getRadius());
      System.out.println(c1.getRadius());
      System.out.println("Area of the circle = "+c1.getArea());
      System.out.println("Perimeter of the circle = "+c1.getPerimeter());
      System.out.println(c2);

Rectangle r1 = new Rectangle();
         r1.setWidth(5);
         r1.setLength(10);
      System.out.println(r1.getWidth());
      System.out.println(r1.getLength());
      System.out.println(r1);
      System.out.println(r1.getArea());
      System.out.println(r1.getPerimeter());

Square s = new Square (5);
s.setSide(10);

      System.out.println(s.getSide());
      System.out.println(s);
      System.out.println("Area "+s.getArea());
      System.out.println("Perimeter "+s.getPerimeter());


}