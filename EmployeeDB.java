package sQLDatabse;

public class EmployeeDB {
	
	private String userName;
	private String pass;
	
	private boolean connect;
	
	private Employee[] db = new Employee[10];
	
	private int count = 0;
	
	private int index = 0;
	
	private EmployeeDB() {
		// TODO Auto-generated constructor stub
	}

	public EmployeeDB(String userName, String pass) {
		super();
		this.userName = userName;
		this.pass = pass;
		System.out.println("DataBase Is Created !");
	}
	public void login(String userName , String pass)
	{
		if (this.userName.equals(userName) && this.pass.equals(pass)) {
			
			connect = true;
			
			System.out.println("Database Is Connected !");
		} else {
			System.out.println("Could not resolve the connect identifier specified !");
		}
	}
	public boolean addEmployee(String name, int empId,String job, int deptNo, int managerNo, String hireDate, double sal, double comm)
	{
		if (connect && count<(0.75*db.length)) {
			db[index] = new Employee(name, empId,job, deptNo, managerNo, hireDate, sal, comm);
			count++;
			index++;
			
			return true;
		}
		else if (connect) {
			Employee[] temp = new Employee[db.length*2];
			for (int i = 0; i < db.length; i++) {
				temp[i] = db[i];
			}
			db = temp;
			db[index] = new Employee(name, empId,job, deptNo, managerNo, hireDate, sal, comm);
			count++;
			index++;
			
			return true;
		}
		else {
			System.out.println("Could not resolve the connect identifier specified !");
			return false;
		}
	}
	public void showDB()
	{
		if (connect) {
			for (int i = 0; i < db.length; i++) {
				if(db[i]!=null)
				System.out.println(db[i]);
			}
		}
		else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
		
	}
	public void searchByJob(String job)
	{
		if (connect) {
			for (int i = 0; i <count; i++) {
				if (db[i].job.equalsIgnoreCase(job)) {
					System.out.println(db[i]);

				}
			}
		}
		else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
		
	}
	public void searchByDeptNo(int deptNo)
	{
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].deptNo == deptNo) {
					System.out.println(db[i]);
				}
			}
		}
		else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
		
	}
	public void searchBySalary(double sal , char ch)
	{
		boolean check = false;
		if (connect) {
			switch (ch) {
			case '<' :
				for (int i = 0; i < count; i++) {
					if (db[i].sal<sal) {
						check = true;
						System.out.println(db[i]);
					}
				}
				if (!check) {
					System.out.println("No Rows Selected !");
				}
				break;
				
			case '>' :
				for (int i = 0; i < count; i++) {
					if (db[i].sal>sal) {
						check = true;
						System.out.println(db[i]);
					}
				}
				if (!check) {
					System.out.println("No Rows Selected !");
				}
				break;
				
			case '=' :
				for (int i = 0; i < count; i++) {
					if (db[i].sal==sal) {
						check = true;
						System.out.println(db[i]);
					}
				}
				if (!check) {
					System.out.println("No Rows Selected !");
				}
				break;



			default:
				System.out.println("Invalid Relational Operator");
				break;
			}
		} else {
			System.out.println("Could not resolve the connect identifier specified !");
		}
	}
	private int searchName(String name)
	{
		boolean check = false;
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].name.equalsIgnoreCase(name)) {
					check = true;
					return db[i].empId;
				}
			}
			if (!check) {
				return -1;
			}
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
		return -1;
	}
	public void searchByName(String name)
	{
		boolean check = false;
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].name.equalsIgnoreCase(name)) {
					check = true;
					System.out.println(db[i]);
				}
			}
			if (!check) {
				System.out.println("No Row Selected!");
			}
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	
	}
	public void workingUnderManager(String managerName)
	{
		boolean check = false;
		if (connect) {
			int id = searchName(managerName);
			for (int i = 0; i < count; i++) {
				if (db[i].managerNo==id) {
					check = true;
					System.out.println(db[i]);
				}
			}
			if (!check) {
				System.out.println("No Row Selected!");

			}
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	}
	public void maxSalary()
	{
		if (connect) {
			double max = 0;
			int maxIndex = 0;
			for (int i = 0; i < count; i++) {
				if (db[i].sal>max) {
					maxIndex  = i;
					max = db[i].sal;
				}
			}
			System.out.println(db[maxIndex]);
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	}
	public void secondMax()
	{
		if (connect) {
			double max = 0;
			double secondMax = 0;
			int maxIndex = 0;
			int secMaxIndex = 0;
			for (int i = 0; i < count; i++) {
				if (db[i].sal>max) {
					secMaxIndex = maxIndex;
					secondMax = max;
					maxIndex = i;
					max = db[i].sal;
				}
				else if (db[i].sal>secondMax && max != db[i].sal) {
					secondMax = db[i].sal;
				}
			}
			System.out.println(db[secMaxIndex]);
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	}
	public void minSalary()
	{
		if (connect) {
			double min = Double.MAX_VALUE;
			int minIndex =0;
			for (int i = 0; i < count; i++) {
				if (db[i].sal<min) {
					minIndex  = i;
					min = db[i].sal;
				}
			}
			System.out.println(db[minIndex]);
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	}
	public void secondMin()
	{
		if (connect) {
			double min = Double.MAX_VALUE;
			double secondMin = Double.MAX_VALUE;
			int minIndex = 0;
			int secMinIndex = 0;
			for (int i = 0; i < count; i++) {
				if (db[i].sal<min) {
					secMinIndex = minIndex;
					secondMin = min;
					minIndex = i;
					min = db[i].sal;
				}
				else if ( db[i].sal<secondMin && min != db[i].sal) {
					secondMin = db[i].sal;
					secMinIndex = i;
				}
			}
			System.out.println(db[secMinIndex]);
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	}
	public void noManager()
	{
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].managerNo == -1) {
					System.out.println(db[i]);
				}
			}
		} else {
			System.out.println("Could not resolve the connect identifier specified !");

		}
	}
	public void sortBy(String attribute)
	{
		if (attribute == "Salary" || attribute == "EmpID" || attribute == "DeptNo" || attribute == "ManagerNo" || attribute == "Name" || attribute == "Role" ) {
			for (int i = 0; i < count-1; i++) {
				for (int j = 0; j < count - 1 - i; j++) {
					if (swapcheck(db[j], db[j+1], attribute)>0) {
						Employee temp = db[j];
						db[j] = db[j+1];
						db[j+1] = temp;
					}
				}
			}
		} else {
			System.out.println("Attribute Is Not Comparable!");
		}
	}
	private int swapcheck(Employee e1 , Employee e2 , String attribute)
	{
		switch (attribute) {
		case "Salary": return swapCheck0(e1.sal, e2.sal);
		
		case "EmpId": return swapCheck0(e1.empId, e2.empId);
		
		case "ManagerNo": return swapCheck0(e1.managerNo, e2.managerNo);
		
		case "DeptNo": return swapCheck0(e1.deptNo, e2.deptNo);
		
		case "Name" : return e1.name.compareTo(e2.name);
		
		case "Role" : return e1.job.compareTo(e2.job);

		default:
			return -1000;
		}
	}
	private int swapCheck0(double n1 , double n2)
	{
		if (n1>n2) {
			return 1;
			} else if (n1<n2) 
			{
				return -1;				
			} 
		return 0;
	}
	
	
}
