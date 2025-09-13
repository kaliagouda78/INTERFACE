package multiple_inheritance;

public interface A {
	default void m1() {
		System.out.println("interface A");
	}
}
