package multiple_inheritance;
interface v1{
	void m1();
}
interface v2 extends v1{
	void m2();
}
class implemant implements v1,v2{

	@Override
	public void m2() {
System.out.println("Suv");
		
	}

	@Override
	public void m1() {
		System.out.println("kal");
	}
	
}
public class Demo {

	public static void main(String[] args) {
		implemant om=new implemant();
		om.m2();
	}

}
