import java.util.Scanner;

public class EmployeeSalaryChecker{
    public static void main(String [] args){
Scanner scanner = new Scanner(System.in);

System.out.println("Enter Your Name: ");
String name= scanner.nextLine();

System.out.println("Enter Your Salary: ");
double salary=scanner.nextDouble();

System.out.println("Enter Your Experience: ");
int experience=scanner.nextInt();

if (salary >= 50000 && experience>=3){
    System.out.println("You are Senior Employee");
}else if(salary>=30000 && experience>1){
    System.out.println("You are mid level Employee");
}else{
    System.out.println("You are junior employee");
}
System.out.println("Thanks for sharing your details");
System.out.println("Your name is " +name);
System.out.println("Your Salary is "+salary);
System.out.println("your experience is " +experience +"years");
    }

}