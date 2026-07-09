import java.util.*;

public class StudentTry{

public static void main(String[] args){

Scanner input = new Scanner(System.in);
Postgrad firststudent = new Postgrad();
Undergrad secondstudent = new Undergrad();

System.out.println("\nUNDERGRADUATE!");
System.out.println("\nEnter the student name: ");
String nameS1 = input.nextLine();
System.out.println("Enter the student surname: ");
String surnameS1 = input.nextLine();
System.out.println("Enter the student number: ");
int studentNoS1 = input.nextInt();
System.out.println("Enter the student qualification name: ");
String qualificationS1 = input.nextLine();

System.out.println("\nPOSTGRADUATE!");
System.out.println("Enter the student name: ");
String nameS2 = input.nextLine();
System.out.println("Enter the student surname: ");
String surnameS2 = input.nextLine();
System.out.println("Enter the student number: ");
int studentNoS2 = input.nextInt();
System.out.println("Enter the student qualification name: ");
String qualificationS2 = input.nextLine();

firststudent.setName(nameS1);
firststudent.setSurname(surnameS1);
firststudent.setStudentNo(studentNoS1);
firststudent.setQualification(qualificationS1);

secondstudent.setName(nameS2);
secondstudent.setSurname(surnameS2);
secondstudent.setStudentNo(studentNoS2);
secondstudent.setQualification(qualificationS2);

System.out.println(firststudent);

System.out.println(secondstudent);
}

}