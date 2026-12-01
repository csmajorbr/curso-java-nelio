package cap08_poo_classes.aula077_exercicio_fixacao.exercicio01.entities;

public class Rectangle {

    public double width;
    public double height;

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public double diagonal() {
        return Math.hypot(width, height);
    }

    @Override
    public String toString() {
        return String.format("AREA = %.2f%nPERIMETER = %.2f%nDIAGONAL = %.2f",
                area(), perimeter(), diagonal());
    }
}
