package carbuilder;

public class CarBuilderDemo {
    public static void main(String[] args) {
        demonstrateBasicCarCreation();
        demonstrateLuxuryCarCreation();
        demonstrateSportsCarCreation();
        demonstrateErrorHandling();
    }

    private static void demonstrateBasicCarCreation() {
        System.out.println("=== Basic Car Creation ===");

        Car basicCar = Car.builder()
                .make("Toyota")
                .model("Camry")
                .year(2023)
                .build();

        System.out.println("Basic Car: " + basicCar);
        System.out.println();
    }

    private static void demonstrateLuxuryCarCreation() {
        System.out.println("=== Luxury Car Creation ===");

        Car luxuryCar = Car.builder()
                .make("BMW")
                .model("X5")
                .year(2024)
                .color("Black")
                .engine("3.0L Turbo")
                .automatic()
                .withAirConditioning()
                .withGPS()
                .withSunroof()
                .doors(5)
                .build();

        System.out.println("Luxury Car: " + luxuryCar);
        System.out.println();
    }

    private static void demonstrateSportsCarCreation() {
        System.out.println("=== Sports Car Creation ===");

        Car sportsCar = Car.builder()
                .make("Porsche")
                .model("911")
                .year(2024)
                .color("Red")
                .engine("3.8L Twin-Turbo")
                .manual()
                .withGPS()
                .doors(2)
                .build();

        System.out.println("Sports Car: " + sportsCar);
        System.out.println();
    }

    private static void demonstrateErrorHandling() {
        System.out.println("=== Error Handling Demonstration ===");

        try {
            Car.builder()
                    .make("Ford")
                    .build(); // Missing required fields
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            Car.builder()
                    .make("Honda")
                    .model("Civic")
                    .year(1800) // Invalid year
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
