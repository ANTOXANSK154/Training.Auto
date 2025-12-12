package Training.Auto;

import java.util.Scanner;

public class CarInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Создаем объекты через наследование
        Honda honda = new Honda(1, "Honda Fit", "Серый", 2014, 450, 1000000, 50000);
        Mazda mazda = new Mazda(2, "Mazda Bongo", "Белый", 2013, 750, 1500000, 140.5);
        Kamaz kamaz = new Kamaz(3, "Камаз", "Оранжевый", 2023, 20000, 5000000, "Спиздили колёса");

        System.out.print("Введите номер авто (1 - Honda, 2 - Mazda, 3 - Kamaz): ");
                int inputId = scanner.nextInt();

                if (inputId == honda.id) {
                    honda.carInfo();
                } else if (inputId == mazda.id) {
                    mazda.carInfo();
                } else if (inputId == kamaz.id) {
                    kamaz.carInfo();
                }
                else {
                    System.out.println("Авто с номером " + inputId + " не найдено!");
                }

                scanner.close();
            }
        }



