
MultipleCatchExample.java
public class MultipleCatchExample {
public static void main(String[] args) {
 	 try {
           		 int a = 10;
           		 int b = 0;
          		 // int result = a / b;	
         		   int[] arr = new int[5];	
           		 arr[10] = 50;  // Causes ArrayIndexOutOfBoundsException
       	 }
catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: Cannot divide by zero.");
       	 } 
catch (ArrayIndexOutOfBoundsException e) {
         	   System.out.println("ArrayIndexOutOfBoundsException caught: Invalid array index.");
        	} 
	catch (Exception e) {
      	      System.out.println("General Exception caught: " + e);
    	}
	finally {
        		System.out.println("Program continues after exception handling.");
	}
    }
}
