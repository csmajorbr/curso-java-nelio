package cap08_poo_classes.aula078_membros_estaticos.exemplo03.util;

public class Calculator {

    public static final double PI = 3.14159;

    public static double circunference(double radius) {
        return 2.0 * PI * radius;
    }

    public static double volume(double radius) {
        return 4.0 * PI * Math.pow(radius, 3.0) / 3.0;
    }

}
