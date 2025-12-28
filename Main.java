package Employee;
/*
 Project: Employee Management System

 - Created four classes: Company, FullTimeEmployee,
   PartTimeEmployee and Main.

 - To avoid code redundancy created two abstract classes:
   Employee (for full-time and part-time employees) and
   BaseFun (for common functionalities in employee and company).

 - For security created interfaces for each class.

 - Salary calculation is overloaded to support both
   hours and days.

 - Resign method is overridden in FullTimeEmployee
   where employees must submit documents.

*/

public class Main {
    public static void main(String args[]) {
        CmpInt cmp = new Company();
        FullInt emp = new FullEmp();
        cmp.setEmpID(2345);
        cmp.setSalary(100);
        cmp.setEmpTyp("Fulltime");
        emp.setSalary(cmp.getSalary());


        CmpInt cmp1 = new Company();
        PartInt emp1 = new PartEmp();
        cmp1.setEmpID(8765);
        cmp1.setSalary(100);
        cmp1.setEmpTyp("Parttime");
        emp1.setSalary(cmp1.getSalary());

        if (cmp.getEmpTyp().equals("Fulltime")) {
            System.out.println(cmp.getEmpTyp());
            emp.calSal(25,19);
            emp.resign();
        }
        if (cmp1.getEmpTyp().equals("Parttime")) {
            System.out.println(cmp1.getEmpTyp());
            emp1.calSal(90);
            emp1.resign();
        }
    }
}

