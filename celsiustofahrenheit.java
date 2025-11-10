import java.util.Scanner;

public class celsiustofahrenheit {
    public static void main(String[] args) {
        // Celsius to fahrenheit and vice versa

        Scanner scanner = new Scanner(System.in);

        System.out.println("Temperature converter");

        double temperature;
        int option = 0;

        while(option != 1 && option !=2){

            System.out.println("Option 1: Celsius to Fahrenheit");
            System.out.println("Option 2: Fahrenheit to Celsius");
            System.out.println("Please select an option: ");
            option = scanner.nextInt();

            if(option == 1){
                System.out.println("Celsius to Fahrenheit has been selected. Please type in the temperature in Celsius you want to convert to Fahrenheit: ");
                
                temperature = scanner.nextDouble();
    
                double celsiusToFahrenheit = (temperature * 9/5) + 32;
                
                System.out.println(temperature + "°C in Fahrenheit is " + celsiusToFahrenheit + "F");
    
            }else if(option == 2){
                System.out.println("Fahrenheit to Celsius has been selected. Please type in the temperature in Fahrenheit you want to convert to Celsius: ");
    
                temperature = scanner.nextDouble();
    
                double fahrenheitToCelsius = (temperature - 32) * 5/9;
    
                System.out.printf("%.1fF in Celsius is %.2f°C", temperature, fahrenheitToCelsius);
            }else{
                System.out.println("Invalid choice. Please enter 1 or 2. \n");
            }
        }

        scanner.close();
    }
}
