package rensyu11;

public class Book extends TangibleAsset  {
	String color;
	double weight;
	
	public Book(String name, int price, String color, String isbn) {
		super(name, price, color);
		this.color = color;
	}
	
	public String getIsbn() { return this.color; }
	public double getWeight() { return this.weight; }
	public void setWeight(double weight) { this.weight = weight; }
}
