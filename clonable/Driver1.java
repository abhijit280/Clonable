package com.clonable;

class Address{
	String line1;

	public Address(String line1) {
		super();
		this.line1 = line1;
	}
	
}

class Person implements Cloneable {
    private String name;
    Address add;
    Person(String _name, Address _add) {
        this.setName(_name);
        this.add =_add;
    }
//    public Object clone() throws CloneNotSupportedException {
//		return super.clone();
//    	
//    }
    
    @Override
    public Person clone() throws CloneNotSupportedException {
    	// TODO Auto-generated method stub
    	return (Person) super.clone();
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
//class PassByReferenceExample implements Cloneable {
//    void modifyName(Person person) {
//        person.name = "Aman";
//    }
//    public PassByReferenceExample clone() throws CloneNotSupportedException {
//    	PassByReferenceExample modname = (PassByReferenceExample) super.clone();
//		return modname;
//		}
//}
public class Driver1 {
	    public static void main(String[] args) throws CloneNotSupportedException {
	        
	      //  PassByReferenceExample obj = new PassByReferenceExample();
	       // obj.modifyName(person);
	    	Address a = new Address("GFHJK");
	    	
	    	Person person = new Person("Akash",a);
	    	 Person person2 ;
		        person2 = person.clone();
	    	 person2.add.line1 ="Odisha";
	       
	       
	        System.out.println(person.add.line1);
	        System.out.println(person2.add.line1);// Output: Aman (modified)
	    }
	}

