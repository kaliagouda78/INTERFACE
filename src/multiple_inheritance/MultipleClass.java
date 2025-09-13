package multiple_inheritance;

public class MultipleClass implements A,B{

	@Override
	public void m1() {
		System.out.println("mi is implemented");
		A.super.m1();
		B.super.m1();
	}

}
