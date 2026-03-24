package OOPS;

class Student3
{
    //Data Security
    private int rollNo;
    private String name;
    private String address;

    //setter methods
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;

    }
    public void setName(String name){
        this.name = name;

    }
    public void setAddress(String address){
        this.address = address;
    }

    //getter methods
    public int getRollNo(){
        return rollNo;
    }
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }

}
public class StudentApp {
    public static void main(String[] args)
    {
        Student3 s1 = new Student3();
        //calling setter method
        s1.setRollNo(10);
        s1.setName("Khushi");
        s1.setAddress("Dancer");

        //Calling getter method
        System.out.println("RollNo is:: "+s1.getRollNo());
        System.out.println("Name is :: "+s1.getName());
        System.out.println("Address is:: "+s1.getAddress());
    }
}
//RollNo is:: 10
//Name is :: Khushi
//Address is:: Dancer
