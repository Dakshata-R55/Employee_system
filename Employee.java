package Employee;

public abstract class Employee extends BaswFun implements EmpInt {
    public void calSal(int hours){
        int sal=(hours*this.getSalary());
        System.out.println("salary calculated");
        System.out.println("total salary :"+ sal);
    }
    public void calSal(int days,int hours){
        int sal=(hours*this.getSalary()+((days*24)*this.getSalary()));
        System.out.println("salary calculated");
        System.out.println("total salary :"+ sal);
    }

    public void resign(){
        System.out.println("resignation submitted");
    }
}
