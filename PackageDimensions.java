import java.util.Scanner;

public class PackageDimensions {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();

        System.out.print("Enter height: ");
        double height = input.nextDouble();

        // ✅ Validation: Check for negative or zero dimensions
        if (length <= 0 || width <= 0 || height <= 0) {
            System.out.println("❌ Error: All dimensions must be positive numbers!");
        } else {
            double volume = length * width * height;

            System.out.println("\n📦 The package dimensions are: "
                    + length + " x " + width + " x " + height);
            System.out.println("📏 Volume: " + volume + " cubic units");
        }

        input.close();
    }
}
