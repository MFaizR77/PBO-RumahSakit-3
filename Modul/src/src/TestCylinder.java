public class TestCylinder { // save as "TestCylinder.java"
    public static void main (String[] args) {
        // Cylinder dengan default color, radius=1.0, height=1.0
        Cylinder c1 = new Cylinder();
        System.out.println("Cylinder c1:"
                + " radius=" + c1.getRadius()
                + " height=" + c1.getHeight()
                + " surface area=" + c1.getArea()
                + " volume=" + c1.getVolume());
        System.out.println(c1.toString());

        // Cylinder dengan height=10.0, radius default=1.0
        Cylinder c2 = new Cylinder(10.0);
        System.out.println("Cylinder c2:"
                + " radius=" + c2.getRadius()
                + " height=" + c2.getHeight()
                + " surface area=" + c2.getArea()
                + " volume=" + c2.getVolume());
        System.out.println(c2.toString());

        // Cylinder dengan radius=2.0, height=10.0
        Cylinder c3 = new Cylinder(2.0, 10.0);
        System.out.println("Cylinder c3:"
                + " radius=" + c3.getRadius()
                + " height=" + c3.getHeight()
                + " surface area=" + c3.getArea()
                + " volume=" + c3.getVolume());
        System.out.println(c3.toString());

        // Cylinder dengan radius=2.0, height=5.0, color="blue"
        Cylinder c4 = new Cylinder(2.0, 5.0, "blue");
        System.out.println("Cylinder c4:"
                + " radius=" + c4.getRadius()
                + " height=" + c4.getHeight()
                + " color=" + c4.getColor()
                + " surface area=" + c4.getArea()
                + " volume=" + c4.getVolume());
        System.out.println(c4.toString());
    }
}
