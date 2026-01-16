import java.util.Arrays;
import java.util.Comparator;

/**
 * Базовий клас для автомобіля.
 */
abstract class Car {
    private String model;
    private double price;
    private double fuelConsumption; // л/100 км
    private int maxSpeed;

    public Car(String model, double price, double fuelConsumption, int maxSpeed) {
        this.model = model;
        this.price = price;
        this.fuelConsumption = fuelConsumption;
        this.maxSpeed = maxSpeed;
    }

    public double getPrice() { return price; }
    public double getFuelConsumption() { return fuelConsumption; }
    public int getMaxSpeed() { return maxSpeed; }
    public String getModel() { return model; }

    @Override
    public String toString() {
        return String.format("%s: Ціна=%.2f$, Витрата=%.1fл, Швидкість=%dкм/год", 
                             model, price, fuelConsumption, maxSpeed);
    }
}

/**
 * Класи-нащадки для різних типів авто.
 */
class EconomyCar extends Car {
    public EconomyCar(String model, double price, double fuelConsumption, int maxSpeed) {
        super(model, price, fuelConsumption, maxSpeed);
    }
}

class BusinessCar extends Car {
    public BusinessCar(String model, double price, double fuelConsumption, int maxSpeed) {
        super(model, price, fuelConsumption, maxSpeed);
    }
}

class SportCar extends Car {
    public SportCar(String model, double price, double fuelConsumption, int maxSpeed) {
        super(model, price, fuelConsumption, maxSpeed);
    }
}

/**
 * Клас Таксопарк, що містить масив об'єктів.
 */
class TaxiPark {
    private Car[] cars;

    public TaxiPark(Car[] cars) {
        if (cars == null || cars.length == 0) {
            throw new IllegalArgumentException("Таксопарк не може бути порожнім.");
        }
        this.cars = cars;
    }

    /**
     * Підрахунок загальної вартості автопарку.
     */
    public double calculateTotalPrice() {
        double total = 0;
        for (Car car : cars) {
            total += car.getPrice();
        }
        return total;
    }

    /**
     * Сортування за витратами палива.
     */
    public void sortByFuelConsumption() {
        Arrays.sort(cars, Comparator.comparingDouble(Car::getFuelConsumption));
    }

    /**
     * Пошук автомобіля за діапазоном швидкості.
     */
    public Car findCarBySpeedRange(int min, int max) {
        for (Car car : cars) {
            if (car.getMaxSpeed() >= min && car.getMaxSpeed() <= max) {
                return car;
            }
        }
        return null;
    }

    public void printCars() {
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}

public class main {
    public static void main(String[] args) {
        try {
            Car[] fleet = {
                new EconomyCar("Renault Logan", 12000, 6.5, 160),
                new BusinessCar("Toyota Camry", 35000, 8.2, 210),
                new SportCar("Porsche 911", 120000, 12.5, 310)
            };

            TaxiPark myPark = new TaxiPark(fleet);

            System.out.println("Автопарк:");
            myPark.printCars();

            System.out.printf("\nЗагальна вартість таксопарку: %.2f$\n", myPark.calculateTotalPrice());

            System.out.println("\nСортування за витратами палива:");
            myPark.sortByFuelConsumption();
            myPark.printCars();

            int minS = 200, maxS = 250;
            System.out.printf("\nПошук авто зі швидкістю %d-%d км/год:\n", minS, maxS);
            Car found = myPark.findCarBySpeedRange(minS, maxS);
            System.out.println(found != null ? found : "Авто не знайдено.");

        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}