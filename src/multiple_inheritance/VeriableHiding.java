package multiple_inheritance;
interface AD{
	int x=10;
}
abstract class cd{
	int  x=20;
}
class demo21 extends cd implements AD{
int x=300;
	void room() {
		int i = super.x;
	}
}
public class VeriableHiding {

	public static void main(String[] args) {
		demo21 c=new demo21();
		System.out.println(AD.x);
		System.out.println();

	}

}
