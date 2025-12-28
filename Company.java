package Employee;

public class Company extends BaswFun implements CmpInt {
    String empTyp;
    int workHours;

    public String getEmpTyp(){
        return empTyp;
    }
    public int getWorkHours(){
        return workHours;
    }
    public void  setEmpTyp(String emptyp){
        this.empTyp=emptyp;
    }
    public void setWorkHours(int hours){
        this.workHours=hours;
    }
}
