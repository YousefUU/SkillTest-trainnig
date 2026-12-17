import java.awt.Color;

public class Hexagon {
    private double[] x = new double[6];
    private double[] y = new double[6];
    private Color color;

    public Hexagon(double[] xCoords, double[] yCoords, Color c) {
        for (int i = 0; i < 6; i++) {
            x[i] = xCoords[i];
            y[i] = yCoords[i];
        }
        color = c;
    }

    // Your method here

    public void draw() {
        StdDraw.setPenColor(color);
        StdDraw.filledPolygon(x, y);
    }

    public static void main(String[] args) {
        double[] x = {1, 2, 3, 3, 2, 1};
        double[] y = {1, 0, 1, 2, 3, 2};
        Hexagon h = new Hexagon(x, y, Color.green);
        StdDraw.setXscale(0, 4);
        StdDraw.setYscale(0, 4);
        h.draw();
        h.colorChange();
        h.draw();
        System.out.println(h.area());
        System.out.println(h.perimeter());
        // Print what your method returns
    }
    public double area (){
        double sum1 = 0;
        double sum2 = 0;
        for (int i = 0; i < 6; i++){
            int next = (i +1) %6;
           sum1+= x[i] *y[next];
           sum2+= y[i] *x[next];
        }
        return 0.5* Math.abs(sum1 - sum2);
    }
    public double perimeter(){

        double sum = 0;
        for (int i = 0; i < 6; i++){
            int next = (i+1) %6;
            double p = Math.sqrt(Math.pow(x[next]-x[i],2) + Math.pow(y[next]-y[i],2));
            sum+=p;
        } return sum;

    }
    public void colorChange(){
        int r = (int)(Math.random()*256);
        int g = (int)(Math.random()*256);
        int b = (int)(Math.random()*256);
        this.color = new Color(r,g,b);
        //this.color = new Color(128,128,128);
        //this.color = Color.GRAY;

    }
}