
/** Represents a rectangle with width and height. */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a {@code Rectangle} with the specified width and height.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Computes the area of this rectangle.
     *
     * @return the area ({@code width * height})
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales both dimensions of this rectangle by the given factor.
     *
     * @param factor the scaling multiplier
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Checks whether this rectangle has a strictly greater area than another.
     *
     * @param other the other rectangle to compare against
     * @return {@code true} if this rectangle's area is greater than {@code other}'s area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}