package main;

abstract class Toy {
    protected String name;
 
    Toy(String name) {
        this.name = name;
    }
 
    public void squawk() {
    	System.out.println(this.name + "はガアガア鳴く");
    }
}