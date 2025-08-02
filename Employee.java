package sQLDatabse;

public class Employee {
	
	String name;
	int empId;
	int deptNo;
	int managerNo;
	String hireDate;
	double sal;
	double comm;
	String job;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, int empId,String job, int deptNo, int managerNo, String hireDate, double sal, double comm) {
		super();
		this.name = name;
		this.empId = empId;
		this.deptNo = deptNo;
		this.managerNo = managerNo;
		this.hireDate = hireDate;
		this.sal = sal;
		this.comm = comm;
		this.job = job;
	}

	@Override
	public String toString() {
		return "[name=" + name + ", empId=" + empId + ", job=" + job + ", deptNo=" + deptNo + ", managerNo=" + managerNo
				+ ", hireDate=" + hireDate + ", sal=" + sal + ", comm=" + comm + "]";
	}
	
	
}
