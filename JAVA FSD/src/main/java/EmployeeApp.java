//Local Chhanning
class Employee{
	int emp_id;
	String name;
	int salary;
	 
	public Employee() {
	  this(101,"Surbhi",34500);
		System.out.println("0 parameterized constructor is called");
	
		
	}
	public Employee(int emp_id) {
		System.out.println("1 parameterized constructor is called");
	}
	public Employee(int emp_id,String name) {
		this(101);
		System.out.println("2 parametrerized const is called");
	}
	public Employee(int emp_id,String name ,int salary) {
		this(101,"Surbhi");
		System.out.println("3 parameter constructor is called");
	}
}
public class EmployeeApp {
 public static void main(String args[]) {
	
	
 Employee e = new Employee();
}
}
