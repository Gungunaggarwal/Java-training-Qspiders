package filehandlingexample;


import java.io.Serializable;
//serialization
//the objects which are present we are converting into binary language
//serializable interface is marker interface-which doesnt contain any method,fields or properties
//serializable used to convert object to byte format and reverse that is convert from byte to 
//java object format is called deserialization
public class Student implements Serializable{
	int id;
	String name;
	Student(int id,String name){
		this.id=id;
		this.name=name;
	}
	//serialization
}