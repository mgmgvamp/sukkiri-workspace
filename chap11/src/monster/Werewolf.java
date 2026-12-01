package monster;

public class Werewolf extends WalkingMonster {
	String name = "ワーウルフ";
	
	@Override
	public void attack() {
		System.out.println("かみつく");
	}

}
