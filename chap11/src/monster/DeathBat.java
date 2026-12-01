
package monster;

public class DeathBat extends FlyingMonster {
	String name = "デスバット";
	
	@Override
	public void attack() {
		System.out.println("突っつく");
	}

}
