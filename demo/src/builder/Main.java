package builder;


    public class Main {
        public static void main(String[] args) {
            // Build a customized car using the builder
            Car car = new Car.CarBuilder()
                    .setEngine("V8 Turbo")
                    .setWheels(4)
                    .setSunroof(true)
                    .setColor("Black")
                    .build();

            car.showInfo();
        }
    }


