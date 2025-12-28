package Employee;

public class FullEmp extends Employee implements FullInt{
    public void resShift() {
        System.out.println("extra shift requested");
    }
    @Override
    public void resign(){
        System.out.println("If you want to resign the job you must submit the required documents with valid reason and you have to wait for 2 weeks.");
    }
}
