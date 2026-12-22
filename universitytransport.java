package ques10;



abstract class transport {
    private String RegNo;
    private String Name;
    private int capacity;
    private double FualConsumption;

    transport(String RegNo, String Name, int capacity, double FualConsumption) {
        this.RegNo = RegNo;
        this.Name = Name;
        this.capacity = capacity;
        this.FualConsumption = FualConsumption;
    }
    public String getRegNo() {
        return RegNo;
    }
    public String getName() {
        return Name;

    }

    public int getCapacity() {
        return capacity;
    }
    public double getFualConsumption() {
        return FualConsumption;
    }

    void Dosplay(){
        System.out.println("Reg no = "+getRegNo());
        System.out.println("name = "+getName());
        System.out.println("capacity = "+getCapacity());
        System.out.println("Fual consumption = "+getFualConsumption());
    }

    public abstract double Fualcost(double distance);
}

class Bus extends transport {


    Bus(String RegNo, String Name, int capacity, float FualConsumption) {
        super(RegNo, Name, capacity, FualConsumption);


    }
    @Override
    public double Fualcost(double distance) {
        return distance*getFualConsumption()/100*350;
    }
}

class Van extends transport {
    Van(String RegNo, String Name, int capacity, float FualConsumption) {
        super(RegNo, Name, capacity, FualConsumption);

    }
    @Override
    public double Fualcost(double distance) {
        return distance*getFualConsumption()/100*350;
    }
}

class Car extends transport {


    Car(String RegNo, String Name, int capacity, float FualConsumption) {
        super(RegNo, Name, capacity, FualConsumption);

    }
    @Override
    public double Fualcost(double distance) {
        return distance*getFualConsumption()/100*350;
    }
}

public class universitytransport{
    public static void main(String[] args) {

        transport t1 = new Bus("001","rs ac bus",120,15);
        transport t2 = new Van("002","nicho van",60,20);
        transport t3 = new Car("003","toyoto car",5,12);

        double distance = 100;
        t1.Dosplay();
        System.out.println("fual cost = "+t1.Fualcost( distance));

        System.out.println();
        t2.Dosplay();
        System.out.println("total cost = "+t2.Fualcost(distance));

        System.out.println();
        t3.Dosplay();
        System.out.println("total cost = "+t3.Fualcost(distance));
    }
}