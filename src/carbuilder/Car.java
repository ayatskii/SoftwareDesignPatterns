package carbuilder;

public class Car {
    private final String make;
    private final String model;
    private final int year;
    private final String color;
    private final String engine;
    private final boolean isAutomatic;
    private final boolean hasAirConditioning;
    private final boolean hasGPS;
    private final boolean hasSunroof;
    private final int doors;

    private Car(CarBuilder builder) {
        this.make = builder.make;
        this.model = builder.model;
        this.year = builder.year;
        this.color = builder.color;
        this.engine = builder.engine;
        this.isAutomatic = builder.isAutomatic;
        this.hasAirConditioning = builder.hasAirConditioning;
        this.hasGPS = builder.hasGPS;
        this.hasSunroof = builder.hasSunroof;
        this.doors = builder.doors;
    }

    public static CarBuilder builder() {
        return new CarBuilder();
    }

    @Override
    public String toString() {
        return String.format(
                "Car{make='%s', model='%s', year=%d, color='%s', engine='%s', " +
                        "automatic=%s, airConditioning=%s, GPS=%s, sunroof=%s, doors=%d}",
                make, model, year, color, engine, isAutomatic,
                hasAirConditioning, hasGPS, hasSunroof, doors
        );
    }

    // Getters
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getColor() { return color; }
    public String getEngine() { return engine; }
    public boolean isAutomatic() { return isAutomatic; }
    public boolean hasAirConditioning() { return hasAirConditioning; }
    public boolean hasGPS() { return hasGPS; }
    public boolean hasSunroof() { return hasSunroof; }
    public int getDoors() { return doors; }

    public static class CarBuilder {
        private String make;
        private String model;
        private int year;
        private String color = "White";
        private String engine = "1.6L";
        private boolean isAutomatic = false;
        private boolean hasAirConditioning = false;
        private boolean hasGPS = false;
        private boolean hasSunroof = false;
        private int doors = 4;

        public CarBuilder make(String make) {
            this.make = make;
            return this;
        }

        public CarBuilder model(String model) {
            this.model = model;
            return this;
        }

        public CarBuilder year(int year) {
            validateYear(year);
            this.year = year;
            return this;
        }

        public CarBuilder color(String color) {
            this.color = color;
            return this;
        }

        public CarBuilder engine(String engine) {
            this.engine = engine;
            return this;
        }

        public CarBuilder automatic() {
            this.isAutomatic = true;
            return this;
        }

        public CarBuilder manual() {
            this.isAutomatic = false;
            return this;
        }

        public CarBuilder withAirConditioning() {
            this.hasAirConditioning = true;
            return this;
        }

        public CarBuilder withGPS() {
            this.hasGPS = true;
            return this;
        }

        public CarBuilder withSunroof() {
            this.hasSunroof = true;
            return this;
        }

        public CarBuilder doors(int doors) {
            validateDoors(doors);
            this.doors = doors;
            return this;
        }

        public Car build() {
            validateRequiredFields();
            return new Car(this);
        }

        private void validateYear(int year) {
            if (year < 1900 || year > 2025) {
                throw new IllegalArgumentException("Year must be between 1900 and 2025");
            }
        }

        private void validateDoors(int doors) {
            if (doors < 2 || doors > 5) {
                throw new IllegalArgumentException("Doors must be between 2 and 5");
            }
        }

        private void validateRequiredFields() {
            if (make == null || make.trim().isEmpty()) {
                throw new IllegalStateException("Make is required");
            }
            if (model == null || model.trim().isEmpty()) {
                throw new IllegalStateException("Model is required");
            }
            if (year == 0) {
                throw new IllegalStateException("Year is required");
            }
        }
    }
}
