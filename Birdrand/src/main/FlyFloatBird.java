package main;

abstract class FlyFloatBird extends Bird implements Floatable, Flyable {
    FlyFloatBird(String name) {
        super(name);
    }
    
    @Override
	public void fly() {
		System.out.println(this.name +"は空を飛べます");
		
	}
    
    @Override
	public void floats() {
		System.out.println(this.name + "は水に浮かんでます。");
		
	}
}