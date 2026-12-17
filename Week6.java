import java.awt.Color;
public class Week6{
	
	public static void main(String [] args){

		Picture pic = new Picture("baboon.jpg");
		for (int i =0; i < pic.width(); i++){
			for(int j =0; j < pic.height(); j++){
				Color original = pic.get(i,j);
				int r = original.getRed();
				int g = original.getGreen();
				int b = original.getBlue();
				Color newColor = new Color(r,g,0); 
				pic.set(i,j,newColor);
			}
		}
		pic.show();
	}

}