public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        System.out.println(s1);
        Shape s2 = new Shape("blue", false);
        System.out.println(s2);

        Circle2 c1 = new Circle2();
        System.out.println(c1);
        Circle2 c2 = new Circle2(2.5, "red", false);
        System.out.println(c2 + " | Area=" + c2.getArea() + " Perimeter=" + c2.getPerimeter());

        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        Rectangle r2 = new Rectangle(2.0, 5.0, "yellow", true);
        System.out.println(r2 + " | Area=" + r2.getArea() + " Perimeter=" + r2.getPerimeter());

        Square sq1 = new Square();
        System.out.println(sq1);
        Square sq2 = new Square(4.0, "purple", true);
        System.out.println(sq2 + " | Area=" + sq2.getArea() + " Perimeter=" + sq2.getPerimeter());

        // Uji override setWidth dan setLength
        sq2.setWidth(10.0);
        System.out.println("After setWidth(10.0): " + sq2);
        sq2.setLength(7.0);
        System.out.println("After setLength(7.0): " + sq2);
    }
}
