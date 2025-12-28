package Employee;

public abstract class BaswFun implements BaseInt {
   private int empID;
   private int salary;

    public int getEmpID(){
        return empID;
    }
    public int getSalary(){
        return salary;
    }
    public void setEmpID(int id){
        this.empID=id;
    }
    public void setSalary(int sal){
        this.salary=sal;
    }
}
