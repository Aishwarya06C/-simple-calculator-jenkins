package com.calculator;

public class calc {

	 public int add(int a, int b) { 
	        return a + b; 
	    }
	    public int subtract(int a, int b) { 
	        return a - b; 
	    }

	    public static void main(String[] args) {
	        calc cal = new calc();
	        System.out.println("--- Simple Calculator Execution ---");
	        System.out.println("Addition (5 + 3): " + cal.add(5, 3));
	        System.out.println("Subtraction (5 - 3): " + cal.subtract(5, 3));
	    }
	}
