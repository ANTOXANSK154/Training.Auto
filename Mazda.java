package Training.Auto;
class Mazda extends ParkingLot {
    private double maxSpeed;//добавляем максимальную скорость для данного автомобиля

    // Перечисляем все характеристики данного автомобиля + добавляем maxSpeed,
    //  maxSpeed у нас приватная, поэтому работает только в этом классе
    public Mazda(int id, String model, String color, int age, int lifting, double price, double maxSpeed) {
        super(id, model, color, age, lifting, price);
        this.maxSpeed = maxSpeed;
    }

    @Override
    public void carInfo() {    //Указываем путь на класс carInfo
        super.carInfo();
        System.out.println("Максимальная скорость: " + maxSpeed + " км/ч");
    }

    public double getMaxSpeed() {

        return maxSpeed;
    }
}