package Training.Auto;
class Honda extends ParkingLot {
    private int distance; //добавляем пробег для данного автомобиля

    // Перечисляем все характеристики данного автомобиля + добавляем int distance,
    //  дистанция у нас приватная, поэтому работает только в этом классе
    public Honda(int id, String model, String color, int age, int lifting, double price, int distance) {
        super(id, model, color, age, lifting, price);
        this.distance = distance;
    }

    @Override
    public void carInfo() { //Указываем путь на класс carInfo
        super.carInfo();
        System.out.println("Пробег: " + distance + " км");
    }

    public int getDistance() {
        return distance;
    }
}

//    public void setDistance(int distance) {
//        this.distance = distance;
//    }
//}