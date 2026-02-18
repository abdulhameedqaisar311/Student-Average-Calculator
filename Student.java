import java.util.Scanner;
public class Student{
	String name;
	int marks1,marks2,marks3;
	void calculate_result(){
	int total=marks1+marks2+marks3;
	double average=total/3.0;
	System.out.println("\n Student Name: "+name);
	System.out.println("\n Total Marks: "+total);
	System.out.printf("\n Average: %.2f ",average);
	if(average>=50){
	System.out.print(" Pass");}
	else{
	System.out.print("Fail");}
}


	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	Student s=new Student();
	System.out.print("Enter Student Name: ");
	s.name=sc.nextLine();
	System.out.print("Enter Subject 1 Marks: ");
	s.marks1=sc.nextInt();
	System.out.print("Enter Subject 2 Marks: ");
	s.marks2=sc.nextInt();
	System.out.print("Enter Subject 3 Marks: ");
	s.marks3=sc.nextInt();
	s.calculate_result();

}
}