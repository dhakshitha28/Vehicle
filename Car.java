public class Car extends BaseFunctional implements CarInterface {
    private int carOneDayRent=500;
    public int book(){
        int rent= this.getRentalDays()*this.carOneDayRent;
        System.out.println("Car booking is successful");
        return rent;
    }
    public  String  driverIncluded(){
        return "Driver Included";
    }

    public int cancel(){
        int rent= this.getCancelDays()*this.carOneDayRent;
        System.out.println("Amount credit successful");
        return rent;
    }
}