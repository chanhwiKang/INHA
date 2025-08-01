package calculator;

public class MainClass {

	public static void main(String[] args) {
		int a = 10;
		int b = 5;
		
		MyCalculator c1 = new MyCalculator();
		c1.calAdd(a, b);
		c1.calSub(a, b);
		c1.calMul(a, b);
		c1.calDiv(a, b);
	}

}
