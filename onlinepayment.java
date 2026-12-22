package ques4;

abstract class Payment{
    private String Id;
    private double PaymentAmount;

    Payment(String Id,double PaymentAmount){
        this.Id = Id;
        this.PaymentAmount = PaymentAmount;
    }

    public String getId() {
        return Id;
    }
    public double getPaymentAmount() {
        return PaymentAmount;
    }

    void Display(){
        System.out.println("user id = "+getId());
        System.out.println("Payment amount = "+getPaymentAmount());
    }

    public abstract void PaymentProcess();

}
class CreditCard extends Payment{


    CreditCard(String Id,double PaymentAmount){

        super(Id,PaymentAmount);

    }

    @Override
    public void PaymentProcess(){
        Display();
        System.out.println("Credit Card Payment");
    }


}

class Paypal extends Payment{


    Paypal(String Id,double PaymentAmount){
        super(Id,PaymentAmount);

    }
    @Override
    public void PaymentProcess(){
        Display();
        System.out.println("Paypal Payment");
    }
}

class bankTransfer extends Payment{



    bankTransfer(String Id,double PaymentAmount){
        super(Id,PaymentAmount);


    }
    @Override
    public void PaymentProcess(){

        Display();
        System.out.println("bank Transfer Payment");
    }
}

public class onlinepayment{
    public static void main(String[] args) {

        Payment p1 = new Paypal("001",3000d);
        Payment p2 = new bankTransfer("12345",4000d);
        Payment p3 = new CreditCard("432",5000d);

        p1.PaymentProcess();

        System.out.println();


        p2.PaymentProcess();
    }
}
