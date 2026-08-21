package com.clonable;
class Name implements Cloneable{
	String accountHolder;

	public Name(String accountHolder) {
		super();
		this.accountHolder = accountHolder;
	}
	public Name clone() throws CloneNotSupportedException {
		
		return (Name) super.clone();
		}
	
}
class Bank implements Cloneable{
	Name nameofAccounter;
	int Balance ;
	String ifscCode;
	String branchName;
	public Bank(Name nameofAccounter,int balance, String ifscCode, String branchName) {
		super();
		this.Balance = balance;
		this.ifscCode = ifscCode;
		this.branchName = branchName;
		this.nameofAccounter = nameofAccounter;
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		Bank bank = (Bank) super.clone();
		bank.nameofAccounter = this.nameofAccounter.clone();
		return bank;
	}
}
public class Driver {
	
	public static void main(String[] args) throws CloneNotSupportedException{
	
		Name name = new Name("Abhijit Pradhan");
		Bank bank = new Bank(name, 2000, "PUNB52255", "PNBGMBD");
		Bank bank2;
		bank2 = (Bank) bank.clone();
//		System.out.println(bank.nameofAccounter.accountHolder);
//		System.out.println(bank2.nameofAccounter.accountHolder);
		bank2.nameofAccounter.accountHolder = "Biswajeet Pradhan";
		System.out.println(bank2.nameofAccounter.accountHolder);
		System.out.println(bank.nameofAccounter.accountHolder);
}
}
