package ques8;



abstract class SmartDevice{

    private String DeviceId;
    private String DeviceName;
    private String Status;

    SmartDevice(String DeviceId,String DeviceName){
        this.DeviceId=DeviceId;
        this.DeviceName=DeviceName;
        this.Status= "OFF";
    }

    public String getDeviceId(){
        return DeviceId;
    }

    public String getDeviceName(){
        return DeviceName;
    }

    public String getStatus(){
        return Status;
    }

    void Display(){
        System.out.println("Device Name: "+getDeviceId());
        System.out.println("Device ID: "+getDeviceName());
        System.out.println("status: "+getStatus());
    }

    public void setStatus(String Status){
        this.Status=Status;
    }

    public abstract void Turnon();

    public abstract void Turnoff();

}

class SmartLight extends SmartDevice {

    SmartLight(String DeviceId,String DeviceName){
        super(DeviceId,DeviceName);
    }

    @Override
    public void Turnon() {
        setStatus("ON");
        System.out.println("Smart light is on");
    }

    @Override
    public void Turnoff() {
        setStatus("OFF");
        System.out.println("Smart light is off");
    }
}

class Smartpan extends SmartDevice {
    Smartpan(String DeviceId,String DeviceName){
        super(DeviceId,DeviceName);
    }

    @Override
    public void Turnon() {
        setStatus("ON");
        System.out.println("Smartpan is on");
    }

    @Override
    public void Turnoff() {
        setStatus("OFF");
        System.out.println("Smartpan is off");
    }
}

class Smarttv extends SmartDevice {
    Smarttv(String DeviceId,String DeviceName){
        super(DeviceId,DeviceName);
    }

    @Override
    public void Turnon() {
        setStatus("ON");
        System.out.println("Smartpan is on");

    }
    @Override
    public void Turnoff() {
        setStatus("OFF");
        System.out.println("Smartpan is off");
    }
}






public class smarthome{
    public static void main(String[] args) {

        SmartDevice d1 = new SmartLight("001","Smartpan");
        SmartDevice d2 = new Smartpan("002","Smart pan");
        SmartDevice d3  = new SmartLight("003","Smart light");

        d1.Turnon();
        d1.Display();

    }
}
