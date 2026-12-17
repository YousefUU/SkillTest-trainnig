import java.awt.Color;
public class Week62{
	public static void main (String[] args){
		Picture pic = new Picture("baboon.jpg");
		for(int i = 0; i < pic.width(); i++){
			for(int j = 0; j <pic.height();j++){
				Color original = pic.get(i,j);
				if(i <=10 || j <=10 || i >= pic.width() - 10 || j >= pic.height() - 10){
					pic.set(i,j,Color.BLACK);
				}

			}
		}




		pic.show();
	}
}