package com.tnsif.sprigcoreexample;

public class College {
	
	     private Student student;
	     public College() {
	    	 System.out.println("College object created");
	     }
	     public void setStudent(Student student) {
	    	 this.student = student;
	     }
	     public void show() {
	    	      System.out.println("welcome to College");
	    	      student.display();
	     }
	
}
