package Training.Auto;

import java.util.Scanner;

//========= ДЛЯ ВЫБОРА АВТО НАЖМИТЕ 1, 2, ИЛИ 3 ========

class ParkingLot {
    protected int id;
    protected String model;
    protected String color;
    protected int age;
    protected int lifting;
    protected double price;

    public ParkingLot(int id, String model, String color, int age, int lifting, double price) {
        this.id = id;
        this.model = model;
        this.color = color;
        this.age = age;
        this.lifting = lifting;
        this.price = price;
    }

    public ParkingLot() {
    }

    public void carInfo() {
        System.out.println("=== Информация о автомобиле ===");
        System.out.println("ID: " + id);
        System.out.println("Марка авто: " + model);
        System.out.println("Цвет авто: " + color);
        System.out.println("Год выпуска: " + age + " год");
        System.out.println("Грузоподъёмность: " + lifting + " кг");
        System.out.println("Стоимость авто: " + price + " рублей");
    }
}