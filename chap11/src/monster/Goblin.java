package monster;

public class Goblin extends WalkingMonster {
	String name = "ゴブリン";
	
	@Override
	public void attack() {
		System.out.println("ナイフで斬りつける");
	}
	
	
}
