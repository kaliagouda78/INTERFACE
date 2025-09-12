package e_commerce_mini_project;

public interface Authenticatable {
	boolean login(String password);
	boolean logout();
}
