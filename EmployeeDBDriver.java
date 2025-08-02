package sQLDatabse;

public class EmployeeDBDriver {
	public static void main(String[] args) {
		  EmployeeDB ref = new EmployeeDB("scott", "tiger");

		        ref.login("scott", "tiger");

		        ref.addEmployee("Smith", 7369,"Clerk", 20, 7902, "17/12/1980", 800.0, 0.0);
		        ref.addEmployee("Allen", 7499,"Salesman", 30, 7698, "20/02/1981", 1600.0, 300.0);
		        ref.addEmployee("Ward", 7521,"Salesman", 30, 7698, "22/02/1981", 1250.0, 500.0);
		        ref.addEmployee("Jones", 7566, "Manager", 20, 7839, "02/04/1981", 2975.0, 0.0);
		        ref.addEmployee("Martin", 7654,"Salesman", 30, 7698,  "28/09/1981", 1250.0, 1400.0);
		        ref.addEmployee("Blake", 7698, "Manager", 30, 7839, "01/05/1981", 2850.0, 0.0);
		        ref.addEmployee("Clark", 7782, "Manager", 10, 7839, "09/06/1981", 2450.0, 0.0);
		        ref.addEmployee("Scott", 7788, "Analyst", 20, 7566,"19/04/1987", 3000.0, 0.0);
		        ref.addEmployee("King", 7839, "President", 10, -1, "17/11/1981", 5000.0, 0.0);
		        ref.addEmployee("Turner", 7844, "Salesman", 30, 7698, "08/09/1981", 1500.0, 0.0);
		        ref.addEmployee("Adams", 7876, "Clerk", 20, 7788, "23/05/1987", 1100.0, 0.0);
		        ref.addEmployee("James", 7900, "Clerk", 30, 7698, "03/12/1981", 950.0, 0.0);
		        ref.addEmployee("Ford", 7902, "Analyst", 20, 7566, "03/12/1981", 3000.0, 0.0);
		        ref.addEmployee("Miller", 7934, "Clerk", 10, 7782, "23/01/1982", 1300.0, 0.0);
		        
//		        ref.showDB();
//		        ref.searchByJob("Clerk");
//		        ref.searchByDeptNo(20);
//		        ref.searchBySalary(1000, '>');
//		        ref.workingUnderManager("jones");
//		        ref.maxSalary();
//		        ref.secondMax();
//		        ref.minSalary();
//		        ref.secondMin();
//		        ref.noManager();
		        ref.sortBy("DeptNo");
		        ref.showDB();

	}
}
