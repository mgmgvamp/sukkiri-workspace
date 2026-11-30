package P365;

public class Main {

	public static void main(String[] args) {
		SuperHero sh = new SuperHero();
		Matango m = new Matango();
		
		System.out.println("攻撃");
		sh.attack(m);   

		sh.fly();

		System.out.println("飛行中に攻撃");
		sh.attack(m);   

		sh.land();

		System.out.println("着地後に攻撃");
		sh.attack(m);   
		

	}

}
