package main;

abstract class FloatBird extends Bird implements Floatable {
    FloatBird(String name) {
        super(name);
    }
    
    @Override
	public void floats() {
		System.out.println(this.name + "は水に浮かんでます。");
		
	}
    @Override
	public void squawk() {
		System.out.println(this.name + "はガアガア鳴く");
	}
}