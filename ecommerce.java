package ques9;



abstract class product {
    private String ProductId;
    private String ProductName;
    private float Price;

    product(String productId, String productName, float price) {
        ProductId = productId;
        ProductName = productName;
        Price = price;
    }

    public String getProductId() {
        return ProductId;
    }


    public String getProductName() {
        return ProductName;
    }

    public float getPrice() {
        return Price;
    }

    void Display()
    {
        System.out.println("Product Id: " + ProductId);
        System.out.println("Product Name: " + ProductName);
        System.out.println("Product Price: " + Price);
    }

    abstract public float calculateDiscount();

    abstract  public float FinalPrice();

}

class Electronics extends product {

    private float DiscoundRate;
    Electronics(String productId, String productName, float price, float DiscoundRate) {
        super(productId, productName, price);
        this.DiscoundRate = DiscoundRate;
    }

    @Override
    public float calculateDiscount() {
        return getPrice()*DiscoundRate/100;
    }

    @Override
    public float FinalPrice() {
        return getPrice()-calculateDiscount();
    }
}

class Clothing extends product {
    private float DiscoundRate;

    Clothing(String productId, String productName, float price, float DiscoundRate) {
        super(productId, productName, price);
        this.DiscoundRate = DiscoundRate;
    }

    @Override
    public float calculateDiscount() {
        return getPrice()*DiscoundRate/100;
    }
    @Override
    public float FinalPrice() {
        return getPrice()-calculateDiscount();
    }
}

class Book extends product {
    private float DiscoundRate;
    Book(String productId, String productName, float price, float DiscoundRate) {
        super(productId, productName, price);
        this.DiscoundRate = DiscoundRate;
    }

    @Override
    public float calculateDiscount() {
        return getPrice()*DiscoundRate/100;
    }
    @Override
    public float FinalPrice() {
        return getPrice()-calculateDiscount();
    }
}

public class ecommerce {
    public static void main(String[] args) {

        product p1 = new Electronics("001", "electric fan", 5000, 5);
        product p2 = new Clothing("002", "t shirt", 2500, 2);
        product p3 = new Book("003", "science book", 1000, 3);

        p1.Display();
        System.out.println("discount amount = " + p1.calculateDiscount());
        System.out.println("finalprice amount = " + p1.FinalPrice());

        System.out.println();
        p2.Display();
        System.out.println("discount amount = " + p2.calculateDiscount());
        System.out.println("finalprice amount = " + p2.FinalPrice());

        System.out.println();
        p3.Display();
        System.out.println("discount amount = " + p3.calculateDiscount());
        System.out.println("finalprice amount = " + p3.FinalPrice());
    }
}
