public class practice6 {
    public static void main(String[] args) {
        System.out.println("=== КАЛЬКУЛЯТОР ЗВИЧАЙНИХ ДРОБІВ ===");
        Fraction f = new Fraction();
        f.setValues(8, 12);
        System.out.print("Дріб 1: ");
        f.printFraction();
        System.out.println();

        f.simplify();
        System.out.print("Після скорочення: ");
        f.printFraction();
        System.out.println(" (десятковий вигляд: " + Math.round(f.toDecimal() * 10000) / 10000.0 + ")");

        System.out.println();
        System.out.println("Додаємо дріб 3/4 до 2/3...");
        System.out.println("Формула: 2/3 + 3/4 = (2*4 + 3*3) / (3*4) = " + (2 * 4 + 3 * 3) + "/" + (3 * 4));

        f.add(3, 4);
        System.out.print("Результат додавання: ");
        f.printFraction();
        System.out.println(" (десятковий вигляд: " + Math.round(f.toDecimal() * 10000) / 10000.0 + ")");
        System.out.println("=====================================");
    }
}

class Fraction {
    private int numerator;
    private int denominator;

    public void setValues(int num, int den) {
        if (den == 0) {
            System.out.println("Помилка: знаменник не може дорівнювати 0!");
            numerator = num;
            denominator = 1;
        } else if (den < 0) {
            numerator = -num;
            denominator = -den;
        } else {
            numerator = num;
            denominator = den;
        }
    }

    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public void simplify() {
        int g = gcd(numerator, denominator);
        numerator = numerator / g;
        denominator = denominator / g;
    }

    public double toDecimal() {
        return (double) numerator / denominator;
    }

    public void add(int otherNum, int otherDen) {
        numerator = numerator * otherDen + otherNum * denominator;
        denominator = denominator * otherDen;
        simplify();
    }

    public void printFraction() {
        if (denominator == 1) {
            System.out.print(numerator);
        } else {
            System.out.print(numerator + "/" + denominator);
        }
    }
}