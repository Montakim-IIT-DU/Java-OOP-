package builder;


    // Step 1: Product Class
    public class Car {
        private String engine;
        private int wheels;
        private boolean sunroof;
        private String color;

        // Private constructor to force use of builder
        private Car(CarBuilder builder) {
            this.engine = builder.engine;
            this.wheels = builder.wheels;
            this.sunroof = builder.sunroof;
            this.color = builder.color;
        }

        public void showInfo() {
            System.out.println("Engine: " + engine);
            System.out.println("Wheels: " + wheels);
            System.out.println("Sunroof: " + sunroof);
            System.out.println("Color: " + color);
        }

        // Step 2: Static Nested Builder Class
        public static class CarBuilder {
            private String engine;
            private int wheels;
            private boolean sunroof;
            private String color;

            public CarBuilder setEngine(String engine) {
                this.engine = engine;
                return this;
            }

            public CarBuilder setWheels(int wheels) {
                this.wheels = wheels;
                return this;
            }

            public CarBuilder setSunroof(boolean sunroof) {
                this.sunroof = sunroof;
                return this;
            }

            public CarBuilder setColor(String color) {
                this.color = color;
                return this;
            }

            public Car build() {
                return new Car(this);
            }
        }
    }


