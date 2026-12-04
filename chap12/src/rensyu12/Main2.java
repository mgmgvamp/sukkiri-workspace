package rensyu12;

public class Main2 {

	public static void main(String[] args) {
		Y[] yy = new Y[2];
		yy[0] = new A();
		yy[1] = new B();
		for (Y y : yy) {
			y.b();
		}
	

	}

}
