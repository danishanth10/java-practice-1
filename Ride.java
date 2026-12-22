package mockexam;



abstract class GreenRide{
    String RegNo;
    String model;
    int  RentelDuration ;


    GreenRide(String RegNo, String model, int RentelDuration) {
        this.RegNo = RegNo;
        this.model = model;
        this.RentelDuration = RentelDuration;
    }


    public String getRegNo() {
        return RegNo;
    }

    public String getModel() {
        return model;

    }

    public int getRentelDuration() {
        return RentelDuration;
    }




    public abstract  float getPerDayPrice();



    public abstract String vehileType();

    public abstract  float claculateReltel();

    public abstract boolean iseligible();


    void Display()
    {
        System.out.println("Reg No : "+getRegNo());
        System.out.println("Model : "+getModel());
        System.out.println("Rentel Duration : "+getRentelDuration()+"Days");
        System.out.println("Perday Price : "+getPerDayPrice());

    }


}

class EconomyCars extends GreenRide {




    EconomyCars(String RegNo, String model, int RentelDuration) {
        super(RegNo, model, RentelDuration);
    }

    @Override
    public String vehileType() {
        return "Economy Cars";
    }

    @Override
    public float getPerDayPrice() {
        return 3500;
    }

    @Override
    public float claculateReltel() {
        return getRentelDuration() * getPerDayPrice();
    }

    @Override
    public boolean iseligible() {
        return getRentelDuration()>=1 && getRentelDuration()<=7;
    }

}

class FamilyVans extends GreenRide{



    FamilyVans(String RegNo, String model, int RentelDuration) {
        super(RegNo,model,RentelDuration);


    }


    @Override
    public float getPerDayPrice() {
        return 6000;
    }

    @Override
    public String vehileType() {
        return "family Vans";
    }


    @Override
    public float claculateReltel() {
        return getPerDayPrice() * getRentelDuration();
    }

    @Override
    public boolean iseligible() {
        return getRentelDuration()>=1 && getRentelDuration()<+14;
    }
}


public class Ride{
    public static void main(String[] args) {

        GreenRide r1 = new EconomyCars("001","audi",3);
        GreenRide r2 = new FamilyVans("002","toyoto",5);

        r1.Display();
        System.out.println(r1.claculateReltel());
        System.out.println(r2.iseligible());
        System.out.println();
        r2.Display();
        System.out.println(r2.claculateReltel());
        System.out.println(r2.iseligible());
    }
}


