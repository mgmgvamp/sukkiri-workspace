package main;

public class Main {

	public static void main(String[] args) {
		Matango m = new Matango();
		m.suffix = "A";
		SuperHero sh = new SuperHero();
		
		sh.fly();
		sh.attack(m);
		m.run();
		sh.land();
		sh.run();
	}

}
