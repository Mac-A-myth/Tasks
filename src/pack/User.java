package pack;


public class User {
	public static void main(String[] args) {
		Employee emp1=new Employee(101,"Smith",40000);
		System.out.println(emp1);
		emp1.setEmpid(101);
		emp1.setEname("Smith");
		emp1.setEmpsal(400000);
		System.out.println(emp1);
	}

}
