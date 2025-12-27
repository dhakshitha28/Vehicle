public abstract class BaseFunctional implements  BaseFunctionInterface {
    private int vehicleNo;
    private int rentalDays;
    private int cancelDays;
    public int getVehicleNo() {

        return this.vehicleNo;
    }

    public void setVehicleNo(int vehicleNo) {
        this.vehicleNo = vehicleNo;
    }


    public int getRentalDays() {
        return this.rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }
    public int getCancelDays() {
        return cancelDays;
    }

    public void setCancelDays(int cancelDays) {
        this.cancelDays = cancelDays;
    }
}