import java.awt.Color;
public class Triangle1{
	  private  double xA;
    private  double yA;
    private  double xB;
    private  double yB;
    private  double xC;
    private  double yC;

    private  Color color;

    public Triangle1(double x1, double y1,
		    double x2, double y2,
		    double x3, double y3,
		    Color c){
        xA = x1;
        yA = y1;
        xB = x2;
        yB = y2;
        xC = x3;
        yC = y3;

        color = c;
    }

    
    public void draw(){
        double [] x = new double[]{xA, xB, xC};
        double [] y = new double[]{yA, yB, yC};
        
        StdDraw.setPenColor(color);
        StdDraw.filledPolygon(x, y);
    }
    public static void main(String[] a) {
        Triangle1 t = new Triangle1(0.0, 0.0, 3.0, 0.0, 3.0, 4.0, Color.RED);
        StdDraw.setXscale(-1, 5);
        StdDraw.setYscale(-1, 5);
     	
       
        t.draw();
        t.displaceV(1.0);
        t.draw();
        System.out.println(t.perimeter());
    }
    public boolean isEquilateral(){

    	double ab = Math.sqrt(Math.pow(xB-xA,2)+Math.pow(yB-yA,2));
    	double bc = Math.sqrt(Math.pow(xC-xB,2)+Math.pow(yC-yB,2));
    	double ca = Math.sqrt(Math.pow(xA-xC,2)+Math.pow(yA-yC,2));



    	return ab == bc &&ab == ca&&bc==ca;
    }
    public void displaceV(double dy){

    	yA +=dy;
    	yB +=dy;
    	yC +=dy;

    }
    public double perimeter(){
    	double ab = Math.sqrt(Math.pow(xB-xA,2)+Math.pow(yB-yA,2));
    	double bc = Math.sqrt(Math.pow(xC-xB,2)+Math.pow(yC-yB,2));
    	double ca = Math.sqrt(Math.pow(xA-xC,2)+Math.pow(yA-yC,2));
    	double p = ab + bc + ca;
    	return p;
    }
}