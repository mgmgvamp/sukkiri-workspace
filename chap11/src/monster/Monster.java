package monster;

public abstract class Monster implements Creature {
	int hp = 50;
	int mp = 10;
	
	public abstract  void attack();
	
	public abstract void  run();
}
