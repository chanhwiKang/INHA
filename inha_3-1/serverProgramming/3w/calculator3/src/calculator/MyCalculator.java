package calculator;

public class MyCalculator {
	public void calculate(int a, int b, ICalculator cal) {
		int value = cal.doOperation(a, b);
		System.out.println("result : " + value);
	}
	
//	public void calAdd(int a, int b, ICalculator cal) {
//		int value = cal.doOperation(a, b);
//		System.out.println("result : " + value);
//	}
//	
//	public void calMul(int a, int b) {
//		ICalculator calculator = new CalMul();
//		int value = calculator.doOperation(a, b);
//		System.out.println("result : " + value);
//	}
//	
//	public void calSub(int a, int b) {
//		ICalculator calculator = new CalSub();
//		int value = calculator.doOperation(a, b);
//		System.out.println("result : " + value); 
//	}
//	
//	public void calDiv(int a, int b) {
//		ICalculator calculator = new CalDiv();
//		int value = calculator.doOperation(a, b);
//		System.out.println("result : " + value); 	
//	}
}
