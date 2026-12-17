import java.awt.Color;
public class Circle{
	private double centerX;
	private double centerY;
	private double radius;
	private Color color;

	public Circle (double x, double y, double r, Color c){
		centerX = x;
		centerY = y;
		radius = r;
		color = c;

	}

	public void draw(){
		StdDraw.setPenColor(color);
		StdDraw.filledCircle(centerX, centerY, radius);

	}
	public static void main(String[] args){
		Circle c = new Circle(2 , 2, 1, Color.blue);
		StdDraw.setXscale(0, 5);
		StdDraw.setYscale(0, 5);
		c.draw();
		System.out.println(c.containsPoint(9,10));
		System.out.println(c.perimeter());
		System.out.println(c.distancetoBorder(5,10));
	}
	public boolean containsPoint(double x, double y){

		double d = Math.sqrt(Math.pow(x-centerX,2)+Math.pow(y-centerY,2));
		
		return d <= radius;
	}
	public double perimeter(){
		double p = Math.PI*2.0*radius;
		return p;
	}
	public double distancetoBorder(double x, double y){
		double d = Math.sqrt(Math.pow(x-centerX,2)+Math.pow(y-centerY,2));
		double dist = d - radius;
		return dist;

	}

}