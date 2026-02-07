package supermarket.products;



public class BeverageProduct extends GroceryProduct implements Drinkable {
	private SugarLevel Sugarlevel;
public BeverageProduct(String name, double price, double discount ,SugarLevel SugarLevel) {
		super(name, price, discount);
		this.Sugarlevel = SugarLevel;
		 
	}

  

public SugarLevel getSugarlevel() {
	return Sugarlevel;
}
public void setSugarlevel(SugarLevel sugarlevel) {
	Sugarlevel = sugarlevel;
}
public String toString() {
	return super.toString()+"SugarLevel:"+ Sugarlevel;
}



@Override
public Boolean isHealthy() {
	 return Sugarlevel!= SugarLevel.ADDED_SUGAR;
}
}
