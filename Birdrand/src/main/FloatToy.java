package main;

abstract class FloatToy extends Toy implements Floatable {
    FloatToy(String name) {
        super(name);
    }
    
    @Override
	public void floats() {
		System.out.println(this.name + "はぷかぷか浮かぶ");
		
	}
    
    @Override
	public void squawk() {
		System.out.println(this.name + "はガアガア鳴く");
	}
}