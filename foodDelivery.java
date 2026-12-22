package ques7;

abstract class Delivery {

    private String DeliveryId;
    private String CustomerName;
    private float Distance;


    Delivery(String DeliveryId, String CustomerName, float Distance) {
        this.DeliveryId = DeliveryId;
        this.CustomerName = CustomerName;
        this.Distance = Distance;

    }

    public String getDeliveryId() {
        return DeliveryId;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public float getDistance() {
        return Distance;
    }



    public abstract float CalculateFee();

    void Display() {
        System.out.println("Delivery Id = " + getDeliveryId());
        System.out.println("CustomerName = " + getCustomerName());
        System.out.println("Distance =  " + getDistance()+ "KM");
    }

}
class NormalDelivery extends Delivery {

    NormalDelivery(String DeliveryId, String CustomerName, float Distance) {
        super(DeliveryId, CustomerName, Distance);
    }
    @Override
    public float CalculateFee() {
        return getDistance()*100;
    }
}

class ExpressDelivery extends Delivery {
    ExpressDelivery(String DeliveryId, String CustomerName, float Distance) {
        super(DeliveryId, CustomerName, Distance);
    }
    @Override
    public float CalculateFee() {
        return getDistance()*150;
    }
}

class SheduleDelivery extends Delivery {

    SheduleDelivery(String DeliveryId, String CustomerName, float Distance) {
        super(DeliveryId, CustomerName, Distance);
    }
    @Override
    public float CalculateFee() {
        return getDistance()*200;
    }
}




public class foodDelivery{
    public static void main(String[] args) {

        Delivery d1 = new NormalDelivery("001","dani",10f);
        Delivery d2 = new ExpressDelivery("002","jina",11f);
        Delivery d3 = new SheduleDelivery("003","kavin",19f);

        d1.Display();
        System.out.println("distance fee = "+d1.CalculateFee());

        System.out.println();

        d2.Display();
        System.out.println("distance fee = "+d2.CalculateFee());

        System.out.println();
        d3.Display();
        System.out.println("distance fee = "+d3.CalculateFee());
    }
}
