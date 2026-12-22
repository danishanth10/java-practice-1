package ques6;



abstract  class Course  {
    private int CourseCode;
    private String CourseName;
    private double BasicCourseFee;
    private double AdditionalCharge;

    Course(int CourseCode, String CourseName, double BasicCourseFee, double AdditionalCharge) {
        this.CourseCode = CourseCode;
        this.CourseName = CourseName;
        this.BasicCourseFee = BasicCourseFee;
        this.AdditionalCharge = AdditionalCharge;
    }

    public int getCourseCode(){
        return CourseCode;
    }
    public String getCourseName() {
        return CourseName;
    }

    public double getBasicCourseFee() {
        return BasicCourseFee;
    }

    public double getAdditionalCharge() {
        return AdditionalCharge;
    }



    void Display() {
        System.out.println("CourseCode : " +getCourseCode());
        System.out.println("CourseName : " +getCourseName());
        System.out.println("BasicCourseFee : " +getBasicCourseFee());
        System.out.println("AdditionalCharge : " +getAdditionalCharge());
    }





    public abstract double FinalFee();

}

class TheoryCourse extends Course  {



    TheoryCourse(int CourseCode, String CourseName, double BasicCourseFee, double AdditionalCharge) {
        super(CourseCode, CourseName, BasicCourseFee, AdditionalCharge);

    }
    @Override
    public double FinalFee() {
        return getAdditionalCharge()+getBasicCourseFee();
    }
}

class PracticeCourse extends Course  {



    PracticeCourse(int CourseCode, String CourseName, double BasicCourseFee, double AdditionalCharge) {
        super(CourseCode, CourseName, BasicCourseFee, AdditionalCharge);
    }
    @Override
    public double FinalFee() {
        return getAdditionalCharge()+getBasicCourseFee();
    }
}

class OnlineCourse extends Course  {



    OnlineCourse(int CourseCode, String CourseName, double BasicCourseFee, double AdditionalCharge) {
        super(CourseCode, CourseName, BasicCourseFee, AdditionalCharge);

    }
    @Override
    public double FinalFee() {
        return getAdditionalCharge()+getBasicCourseFee();
    }

}


public  class universitycourse{
    public static void main(String[] args) {

        Course c1 = new TheoryCourse(100,"software engineering",30000,5000d);
        Course c2 = new TheoryCourse(002,"Computer Science",40000,3000d);
        Course c3 = new TheoryCourse(003,"Data Science",50000,2000d);

        c1.Display();
        System.out.println("final amount = "+c1.FinalFee());

        System.out.println();

        c2.Display();
        System.out.println("final amount = "+c2.FinalFee());

        System.out.println();
        c3.Display();
        System.out.println("final amount = "+c3.FinalFee());


    }


}
