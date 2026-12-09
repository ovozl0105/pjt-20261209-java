package com.office.ex.calculator;

public class Calculator {
	
	public void operate(int n1, int n2, ICalOperator operator) {
		operator.operate(n1, n2);
	}
	
	/*
	//기능 덧셈
	public void calAdd(int n1, int n2) {
		//int result = n1 + n2;
		//System.out.println("result: " + result);
		
		//CalAdd calAdd = new CalAdd();
		//calAdd.calAdd(n1, n2);
		
		ICalOperator calAdd = new CalAdd();
	
	}
	
	// 뺄셈
	public void calsub(int n1, int n2) {
		//int result = n1 - n2;
		//System.out.println("result: " + result);
		
		//CalSub calSub = new CalSub();
		//calSub.calsub(n1, n2);
		
		ICalOperator calSub = new CalSub();
	
	}
	
	// 곱셈
	public void calMul(int n1, int n2) {
		//int result = n1 * n2;
		//System.out.println("result: " + result);
		
		//CalMul calMul = new CalMul();
		//calMul.calMul(n1, n2);
		
		//ICalOperator CalMul = new CalMul();
	
	}
	
	// 나눗셈
	public void calDiv(int n1, int n2) {
		//int result = n1 / n2;
		//System.out.println("result: " + result);
		
		//CalDiv calDiv = new CalDiv();
		//calDiv.calDiv(n1, n2);
		
		ICalOperator CalDiv = new CalDiv();
		oper.operate(n1, n2);
	
	}
*/
}
