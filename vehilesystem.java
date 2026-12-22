package ques2;

abstract class vehicles {
    private String RegistrationNum;
    private String Brand;
    private double RentelPrice;


    vehicles(String RegistrationNum, String Brand, double RentelPrice) {
        this.RegistrationNum = RegistrationNum;
        this.Brand = Brand;
        this.RentelPrice = RentelPrice;

    }

    public String getRegistrationNum(){
        return RegistrationNum;
    }

    public String getBrand(){
        return Brand;
    }

    public double getRentelPrice(){
        return RentelPrice;
    }




    void Display(){
        System.out.println("Registration Number = "+RegistrationNum);
        System.out.println("vehicle brand = "+ Brand);
        System.out.println("Rentel price = "+ RentelPrice);

    }
    abstract public double RentelCost(int Days);
}

class car extends vehicles{



    car(String RegistationNum,String Brand,double RentelPrice){
        super(RegistationNum,Brand,RentelPrice);


    }

    @Override
    public double RentelCost(int Days) {
        return getRentelPrice() *Days;
    }
}

class van extends vehicles {



    van(String RegistationNum, String Brand, double RentelPrice) {
        super(RegistationNum, Brand, RentelPrice);

    }

    @Override
    public double RentelCost(int Days) {
        return getRentelPrice() * Days ;
    }
}
class motorcycle extends vehicles {



    motorcycle(String RegistationNum, String Brand, double RentelPrice) {
        super(RegistationNum, Brand, RentelPrice);

    }

    @Override
    public double RentelCost(int Days) {
        return getRentelPrice()* Days;
    }
}

public class vehilesystem{
    public static void main(String[] args) {

        vehicles v1 = new car("A001","Toyoto",5000d);
        vehicles v2 = new van("B0001","suzuki",6000d);
        vehicles v3 = new motorcycle("C001","Pulsur",1500d);

        v1.Display();
        System.out.println("car details = "+v1.RentelCost(5));

        System.out.println();
        v2.Display();
        System.out.println("van details = "+v2.RentelCost(2));

        System.out.println();
        v3.Display();
        System.out.println("motorcycle details = "+v3.RentelCost(3));
    }
}
