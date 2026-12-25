package s47;

// Provided. Do not edit.
public class Rectangle {
    private double width;
    private double height;
    public Rectangle(double w, double h) {
        width = w;
        height = h;
    }
    public void setSize(double w, double h) {
        if (w > 0 && h > 0) {
            width = w;
            height = h;
        }
    }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double area() { return width * height; }
}
