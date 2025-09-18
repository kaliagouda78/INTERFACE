package interface_1;
interface Member{
	int data=100;
	void m1();
	default void m2(){
		v6();
		v8();
	}
	static void v4() {
	
		v8();
	}
	private void v6() {
		System.out.println("Private Non static mathod of interface ");
	}
	private static void v8() {
		System.out.println("Private Non static mathod of interface ");
	}
}
class Implimantable implements Member{

	@Override
	public void m1() {
		System.out.println("CHiilr class override mathod");
		
	}
	
}
public class InterfaceDemo1 {

	public static void main(String[] args) {
		Member member= new Implimantable();
		member.m1();
		member.m2();
		Member.v4();
	


	}

}
