package Training.Auto;

import java.util.Scanner;

class Kamaz extends ParkingLot {
    private String noWheels;
    public Kamaz(int id, String model, String color, int age, int lifting, double price, String noWheels) {
        super(id, model, color, age, lifting, price);
        this.noWheels = noWheels;
    }
    @Override
    public void carInfo() {    //Указываем путь на класс carInfo
        super.carInfo();
        System.out.println("Конструктивная особенность: " + noWheels);
    }

    public String getnoWheels() {
        return noWheels;
    }

}
