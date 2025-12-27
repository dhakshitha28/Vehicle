public class Bike extends BaseFunctional implements BikeInterface{
    private int bikeOneDayRent=200;
    public int book(){
            int rent= this.getRentalDays()*this.bikeOneDayRent;
            System.out.println("Bike booking is successful");
            return rent;
    }

    public String helmetIncluded() {
        return "Helmet Included";
    }

    public int cancel(){
        int rent= this.getCancelDays()*this.bikeOneDayRent;
        System.out.println("Amount credit successful");
        return rent;
    }
}
