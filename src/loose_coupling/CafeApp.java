package loose_coupling;

public class CafeApp {

	public static void main(String[] args) {
		HotDrinks tea=new Tea();
		Cafe.acceptANdPrepare(tea);
		Cafe.acceptANdPrepare(new Coffee());
		Cafe.acceptANdPrepare(new Boost());

	}

}
