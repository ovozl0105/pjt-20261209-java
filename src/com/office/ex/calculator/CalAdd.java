package com.office.ex.calculator;

public class CalAdd implements ICalOperator{

	private void calAdd(int n1, int n2) {
		int result = n1 + n2;
		System.out.println("result: " + result);
	
	}

	public void operate(int n1, int n2) {
		calAdd(n1, n2);
		
	}
}
