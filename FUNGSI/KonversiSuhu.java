public class KonversiSuhu {

    
    public static double keFahrenheit(double celcius) {
        return (9.0 / 5.0) * celcius + 32;
    }
    public static double keKelvin(double celcius) {
        return celcius + 273.15;
    }
    public static double keReamur(double celcius) {
        return (4.0 / 5.0) * celcius;
    }
    public static void main(String[] args) {
        double suhuC = 25.0;
    System.out.println("Celcius   : " + suhuC + " C");
    System.out.println("Fahrenheit: " + keFahrenheit(suhuC) + " F");
    System.out.println("Kelvin    : " + keKelvin(suhuC) + " K");
    System.out.println("Reamur    : " + keReamur(suhuC) + " R"    );
    }
}
