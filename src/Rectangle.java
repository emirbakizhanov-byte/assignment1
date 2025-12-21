public class Rectangle {

    private double width;
    private double height;
    private int id;
    private static int idGen = 1;

    public Rectangle() {
        id = idGen++;
        setWidth(1.0);
        setHeight(1.0);
    }

    public Rectangle(double width, double height) {
        this();
        setWidth(width);
        setHeight(height);
    }

    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        }
    }

    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        }
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public String toString() {
        return "Rectangle id=" + id + " width=" + width + " height=" + height;
    }
}
