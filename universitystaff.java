package ques5;

abstract  class staffs {
    private String StaffId;
    private String StaffName;
    private String Department;

    staffs(String StaffId, String StaffName, String Department) {
        this.StaffId = StaffId;
        this.StaffName = StaffName;
        this.Department = Department;
    }

    public String getStaffId() {
        return StaffId;
    }

    public String getStaffName() {
        return StaffName;
    }

    public String getDepartment() {
        return Department;
    }

    void Display(){
        System.out.println("Staff Id: "+getStaffId());
        System.out.println("Staff Name: "+getStaffName());
        System.out.println("Department: "+getDepartment());
    }
    public abstract void performDuties();


}

class Doctor extends staffs {

    Doctor(String StaffId, String StaffName, String Department) {

        super( StaffId,StaffName, Department);

    }

    @Override
    public void performDuties() {
        System.out.println("chek patient heath condition");
    }
}

class nurse extends staffs {
    nurse(String StaffId, String StaffName, String Department) {
        super( StaffId,StaffName,Department);
    }

    @Override
    public void performDuties() {
        System.out.println("maintain all patients");
    }
}


class phaarmacist extends staffs {
    phaarmacist(String StaffId, String StaffName, String Department) {
        super( StaffId,StaffName,Department);
    }


    @Override
    public void performDuties() {
        System.out.println("give the medecine");

    }
}



public class universitystaff{
    public static void main(String[] args) {

        staffs s1 = new Doctor("001","dani","cardiology");
        staffs s2 = new nurse("002","thanu","emegency");
        staffs s3 = new phaarmacist("003","thenu","parmecy");

        s1.Display();
        s1.performDuties();

        System.out.println();

        s2.Display();
        s2.performDuties();

        System.out.println();
        s3.Display();
        s3.performDuties();


    }
}
