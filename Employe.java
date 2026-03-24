package com.emloye;

abstract public class  Employe {
	
	protected String name;
	protected String address;
	protected int age;
	protected char gender;
	protected int basicSalary;
 ///NEED TO BE OVERIDE
	
	abstract void totalSalary();
  public Employe(String name,String address,int age,char gender,int basicSalary){
	  setName(name);
	  
	  setAddress(address);
	  
	  
	  setAge(age);
	  setGender(gender);
	  setBasicSalary(basicSalary);
	  
	  
  }
  
  
  //NAME
  public String getName() {
	return name;
  }
  public void setName(String name) {
	  if(name ==null||name.equals("")) {
		  return;
  }
	  this.name=name;}
  
  //ADDRESS
  public String getAddress() {
	return address;
  }
  public void setAddress(String address) {
	this.address = address;
  }
  
  //AGE
  public int getAge() {
	return age;
  }
  public void setAge(int age) {
	  if (age<20||age>65) {
		  return;
	  } 
	this.age = age;
  }
  
  
  
  //GENDER
  
  public char getGender() {
	return gender;
  }
  public void setGender(char gender) {
	  
	  if(gender!='M'||gender!='F'||gender!='T'){return;}
	this.gender = gender;
  }
  
  
  //Salary
  
  public int getBasicSalary() {
	return basicSalary;
  }
  public void setBasicSalary(int basicSalary) {
	  if(basicSalary<5000) {return;}
	this.basicSalary = basicSalary;
  }
  
 

};

class Manager extends Employe{
	
	protected float HRA;
	
	protected Manager(String Name,String address,int age,char gender,int basicSalary,float HRA ){
		super(Name,address,age,gender,basicSalary);
		
		//Employe(Name,address,age,gender,basicSalary);
		this.HRA=HRA;
	}
	
	
	
	
	@override
	void totalSalary(){
			int a=20;}
	
};


class SalesPerson extends Employe{
	
	
	protected float commission;
	SalesPerson(String Name,String address,int age,char gender,int basicSalary,float commission){
		super(Name,address,age,gender,basicSalary);
		
		
		this.commission=commission;
	}
	
	
	
	
	@override
	void totalSalary() {
		int a=50;
	}
};

class Engineer extends Employe{
	protected float overtime;
	
	Engineer(String Name,String address,int age,char gender,int basicSalary,float overtime){
		super(Name,address,age,gender,basicSalary);
		this.overtime=overtime;
	}
		
		@override
		void totalSalary() {
			int a=50;
		}
		
};




