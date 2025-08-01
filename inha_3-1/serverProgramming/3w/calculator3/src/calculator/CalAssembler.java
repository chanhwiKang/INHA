package calculator;

public class CalAssembler {
	MyCalculator calculator;
	CalAdd calAdd;
	
	public CalAssembler() {
		calculator = new MyCalculator();
		calAdd = new CalAdd();
		assemble();
	}
	
	public void assemble() {
		calculator.calculate(10, 5, calAdd);
	}
}
