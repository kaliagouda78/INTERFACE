package e_commerce_mini_project;

public class Customer extends User implements Manageable {
	private String customerId;
    private String[] cartItems;
    private String[] orderHistory;
    private int loyaltyPoints;
    	public Customer(String name, String email, String customerId, int cartSize, int orderSize) {
        super(name, email, customerId); 
        this.customerId = customerId;
        this.cartItems = new String[cartSize];    
        this.orderHistory = new String[orderSize];
        this.loyaltyPoints = 0;
    }

   
    @Override
    public boolean login( String password) {
        return super.login( password);
    }

    @Override
    public boolean add(String item) {
        for (int i = 0; i < cartItems.length; i++) {
            if (cartItems[i] == null) { 
                cartItems[i] = item;
                System.out.println(item + " added to cart.");
                return false;
            }
        }
        System.out.println("Cart is full. Cannot add " + item);
		return false;
    }

   
    @Override
    public boolean remove(String item) {
        for (int i = 0; i < cartItems.length; i++) {
            if (item.equals(cartItems[i])) {
                cartItems[i] = null;
                System.out.println(item + " removed from cart.");
                return false;
            }
        }
        System.out.println(item + " not found in cart.");
		return false;
    }

    
    public void addOrder(String orderId) {
        for (int i = 0; i < orderHistory.length; i++) {
            if (orderHistory[i] == null) {
                orderHistory[i] = orderId;
                System.out.println("Order " + orderId + " added to history.");
                return;
            }
        }
        System.out.println("Order history is full. Cannot add " + orderId);
    }

  
    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
        System.out.println(points + " points added. Total = " + loyaltyPoints);
    }

    public int getCartItemsCount() {
        int count = 0;
        for (String item : cartItems) {
            if (item != null) count++;
        }
        return count;
    }

    public int getOrdersCount() {
        int count = 0;
        for (String order : orderHistory) {
            if (order != null) count++;
        }
        return count;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String[] getCartItems() {
        return cartItems;
    }

    public void setCartItems(String[] cartItems) {
        this.cartItems = cartItems;
    }

    public String[] getOrderHistory() {
        return orderHistory;
    }

    public void setOrderHistory(String[] orderHistory) {
        this.orderHistory = orderHistory;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
}
