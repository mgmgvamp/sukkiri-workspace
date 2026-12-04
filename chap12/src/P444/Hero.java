package P444;

public class Hero extends Character {
	String name;
	int hp;
	
	public void run() {
		System.out.println(this.name + "は逃げ出した");
	}
	
	
	public void attack(Matango m) {
		System.out.println(this.name + "は攻撃した");
	}
}
