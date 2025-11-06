package pack;

public class Employee {
private	int empid;
private	String ename;
public Employee(int empid, String ename, int empsal) {
	this.empid = empid;
	this.ename = ename;
	this.empsal = empsal;
}
@Override
public String toString() {
	return "Employee [empid=" + empid + ", ename=" + ename + ", empsal=" + empsal + "]";
}
private	int empsal;
public int getEmpid() {
	return empid;
}
public void setEmpid(int empid) {
	this.empid = empid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public int getEmpsal() {
	return empsal;
}
public void setEmpsal(int empsal) {
	this.empsal = empsal;
}
}
