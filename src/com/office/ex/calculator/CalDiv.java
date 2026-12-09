package com.office.ex.calculator;

public class CalDiv implements ICalOperator{
	
	private void calDiv(int n1, int n2) {
		int result = n1 / n2;
		System.out.println("result: " + result);

	}

	public void operate(int n1, int n2) {
		calDiv(n1, n2);
		
	}
}
