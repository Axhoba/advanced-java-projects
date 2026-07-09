import java.util.*;
 
public class Student{

private String name;
private String surname;
private int studentNo;

public Student(){

 name = " ";
 surname = " ";
 studentNo = 0;
}
public void setName(String name){
	this.name=name;
}

public void setSurname(String surname){
	this.surname=surname;
}

public void setStudentNo(int studentNo){
	this.studentNo=studentNo;
}

public String getName(){
	return name;
}

public String getSurname(){
	return surname;
}

public int getStudentNo(){
	return studentNo;
}

public String toString(){
	return name + "/t" + surname + "/t" + studentNo;
}
}

class Undergrad extends Student{

private String qualification;

public Undergrad(){
	super();
	qualification=" ";
}

public void setQualification(String qualification){
	this.qualification=qualification;
}

public String getQualification(){
	return ("Qualification for undergraduate: " + qualification);
}

public String toString(){
	return super.getName() + "\t" + super.getSurname() + "\t" + super.getStudentNo() + "\t" + qualification;
}
}

class Postgrad extends Student{

private String qualification;

public Postgrad(){
	super();
	qualification=" ";
}

public void setQualification(String qualification){
	this.qualification=qualification;
}

public String getQualification(){
	return ("Qualification for postgraduate: " +qualification);
}

public String toString(){
	return super.getName() + "\t" + super.getSurname() + "\t" + super.getStudentNo() + "\t" + qualification;
}
}
