package P456;

public abstract class Character {
	String name;
	int hp;
	
	public void run() {
		System.out.println("逃げるよ");
	}
	
	public void attack() {
		System.out.println("攻撃する");
	}
	
	public void printHp() {
		System.out.println(this.hp);
	}
}
