public class Main {
    public static void main (String[] args){
        CustomerInterface customer1=new Customer();
        CustomerInterface customer2=new Customer();
        BikeInterface bike =new Bike();
        CarInterface car=new Car();
        customer1.setVehicleNo(12345);
        customer1.setVehicleType("Bike");
        customer1.setRentalDays(3);
        customer1.setCancelDays(2);
        customer2.setVehicleNo(1234);
        customer2.setVehicleType("Car");
        customer2.setRentalDays(3);
        customer2.setCancelDays(2);
        if(customer1.getVehicleType()=="Bike"){
            System.out.println("CUSTOMER 1");
            bike.setVehicleNo(customer1.getVehicleNo());
            System.out.println("VehicleNo:");
            System.out.println(bike.getVehicleNo());
            bike.setRentalDays(customer1.getRentalDays());
            System.out.println("RentalDays");
            System.out.println(bike.getRentalDays());
            System.out.println("Rent Amount");
            int rent=bike.book();
            customer1.setRent(rent);
            System.out.println((customer1.getRent()));
            System.out.println(bike.helmetIncluded());

            bike.setCancelDays(customer1.getCancelDays());
            System.out.println("Cancel Days");
            System.out.println(bike.getCancelDays());
            System.out.println("cancel amount");
            int remainingAmount= bike.cancel();
            customer1.setRemainingAmount(remainingAmount);
            System.out.println(customer1.getRemainingAmount());

        }
        else{
            System.out.println("CUSTOMER 1");
            car.setVehicleNo(customer1.getVehicleNo());
            System.out.println("VehicleNo:");
            System.out.println(car.getVehicleNo());
            car.setRentalDays(customer1.getRentalDays());
            System.out.println("RentalDays");
            System.out.println(car.getRentalDays());
            System.out.println("Rent Amount");
            int rent=car.book();
            customer1.setRent(rent);
            System.out.println((customer1.getRent()));
            System.out.println(car.driverIncluded());

            car.setCancelDays(customer1.getCancelDays());
            System.out.println("Cancel Days");
            System.out.println(car.getCancelDays());
            System.out.println("cancel amount");
            int remainingAmount= car.cancel();
            customer1.setRemainingAmount(remainingAmount);
            System.out.println(customer1.getRemainingAmount());
        }
        if(customer2.getVehicleType()=="Bike"){
            System.out.println("CUSTOMER 2");
            bike.setVehicleNo(customer2.getVehicleNo());
            System.out.println("VehicleNo:");
            System.out.println(bike.getVehicleNo());
            bike.setRentalDays(customer2.getRentalDays());
            System.out.println("RentalDays");
            System.out.println(bike.getRentalDays());
            System.out.println("Rent Amount");
            int rent=bike.book();
            customer2.setRent(rent);
            System.out.println((customer2.getRent()));
            System.out.println(bike.helmetIncluded());

            bike.setCancelDays(customer2.getCancelDays());
            System.out.println("Cancel Days");
            System.out.println(bike.getCancelDays());
            System.out.println("cancel amount");
            int remainingAmount= bike.cancel();
            customer2.setRemainingAmount(remainingAmount);
            System.out.println(customer2.getRemainingAmount());
        }
        else{
            System.out.println("CUSTOMER 2");
            car.setVehicleNo(customer2.getVehicleNo());
            System.out.println("VehicleNo:");
            System.out.println(car.getVehicleNo());
            car.setVehicleNo(customer2.getVehicleNo());
            car.setRentalDays(customer2.getRentalDays());
            System.out.println("RentalDays");
            System.out.println(car.getRentalDays());
            System.out.println("Rent Amount");
            int rent=car.book();
            customer2.setRent(rent);
            System.out.println((customer2.getRent()));
            System.out.println(car.driverIncluded());

            car.setCancelDays(customer2.getCancelDays());
            System.out.println("Cancel Days");
            System.out.println(car.getCancelDays());
            System.out.println("cancel amount");
            int remainingAmount=car.cancel();
            customer2.setRemainingAmount(remainingAmount);
            System.out.println(customer2.getRemainingAmount());
        }

    }
}