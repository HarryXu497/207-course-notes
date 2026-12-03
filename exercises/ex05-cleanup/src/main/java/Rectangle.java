/**
 * Represents a rectangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle instance with width and height.
   *
   * @param w the width of the rectangle.
   * @param h the height of the rectangle.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return the area of the rectangle.
   */
  public double area() {
    return this.width * this.height;
  }

  /**
   * Scales the rectangle by a given factor.
   *
   * @param factor the factor by which to scale by.
   */
  public void scale(double factor) {
    this.width *= factor;
    this.height *= factor;
  }

  /**
   * Returns if this rectangle is larger than the other.
   *
   * @param other the rectangle to compare to.
   * @return if this rectangle is larger than the other.
   */
  public boolean isLargerThan(Rectangle other) {
    return this.area() > other.area();
  }
}
