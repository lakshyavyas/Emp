package com.emloye;

public class Main {
public static void main(String []args) {
	Employe refOfEmpArr[]=new Employe[10];
	
	for(int i=0;i<5;i++) {
		refOfEmpArr[i]= new Manager("jknsdk","jksdnk",1,'M',25,2);
	}
}
}
