import java.util.Scanner;

public class TempConverter {
    public static void main (String [] args) {

    Scanner scanner = new Scanner(System.in);
    System.out.println("===========================================");
    System.out.println("=== Celsius [°C] to Kelvin [K] Converter ==");
    System.out.println("===========================================\n");

    System.out.print("Celsius [°C]: ");
    double tempCelsius = scanner.nextDouble();

    double calculateKelvin = tempCelsius + 273.15;

    System.out.println("Celsius [°C] to Kelvin [K]: "+ calculateKelvin + "K");

    scanner.close();
    }
}
