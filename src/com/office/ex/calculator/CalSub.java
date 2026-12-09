package com.office.ex.calculator;

public class CalSub implements ICalOperator{
	
	private void calsub(int n1, int n2) {
		int result = n1 - n2;
		System.out.println("result: " + result);
	
	}

	public void operate(int n1, int n2) {
		calsub(n1, n2);
		
	}

}
