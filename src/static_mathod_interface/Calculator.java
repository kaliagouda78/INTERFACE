package static_mathod_interface;

public interface Calculator {
  static double doSum(int x,int y) {
	  return x+y;
  }
  static double doSub(int x,int y) {
	  return x-y;
  }
  static double doMul(int x,int y) {
	  return x*y;
  }
  static double doDiv(int x,int y) {
	  return x/y;
  }
  static double doMod(int x,int y) {
	  return x%y;
  }
}
