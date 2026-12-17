import java.awt.Color;

public class Pentagon {
    private double[] x = new double[5];
    private double[] y = new double[5];
    private Color color;

    public Pentagon(double[] xCoords, double[] yCoords, Color c) {
        for (int i = 0; i < 5; i++) {
            x[i] = xCoords[i];
            y[i] = yCoords[i];
        }
        color = c;
    }

   

    public void draw() {
        StdDraw.setPenColor(color);
        StdDraw.filledPolygon(x, y);
    }

    public static void main(String[] args) {
        double[] x = {1, 2, 3, 2.5, 1.5};
        double[] y = {1, 0, 1, 2, 2};
        Pentagon p = new Pentagon(x, y, Color.orange);
        StdDraw.setXscale(0, 4);
        StdDraw.setYscale(0, 4);
        p.draw();
        p.changeColor();
        p.draw();
        System.out.println(p.perimeter());

    }
    public double perimeter(){
    	double total = 0;
    	for (int i = 0; i < 5; i++){
    		int next = (i+1)%5;
    		double side = Math.sqrt(Math.pow(x[next]-x[i],2)+ Math.pow(y[next]-y[i],2));
    		total += side;
    	}
    	return total;


    }
    public void changeColor(){
    	int r = (int)(Math.random()*256);
    	int g = (int)(Math.random()*256);
    	int b = (int)(Math.random()*256);
    	this.color = new Color (r,g,b);

    }
}