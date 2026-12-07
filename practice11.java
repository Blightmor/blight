import java.util.ArrayList;
import java.util.List;
public class practice11 {
    public static void inspectIntegerCache(int[] testValues) {
        for (int i = 0; i < testValues.length; i++) {
            int val = testValues[i];
            Integer first = Integer.valueOf(val);
            Integer second = Integer.valueOf(val);
            boolean sameObject = first == second;
            boolean sameValue = first.equals(second);
            String source = sameObject ? "IntegerCache" : "Новий об'єкт у Heap!";
            System.out.printf("  Значення: %5d | (a == b): %-5b | a.equals(b): %-5b | Джерело: %s%n",
                    val, sameObject, sameValue, source);
        }
    }

    public static void demonstrateAutoboxingUnderTheHood() {
        Integer boxedInt = Integer.valueOf(42);
        int unboxedInt = boxedInt.intValue();
        System.out.println("  Явне пакування: Integer.valueOf(42) -> " + boxedInt
                + " | Розпакування: .intValue() -> " + unboxedInt);

        List<Integer> sensorData = new ArrayList<>();
        sensorData.add(45);
        sensorData.add(null);
        sensorData.add(-12);
        sensorData.add(88);
        sensorData.add(null);
        sensorData.add(102);
        System.out.println("  Вхідний список із датчиків (з null): " + sensorData);

        int sum = 0;
        String nullIndexes = "";
        for (int i = 0; i < sensorData.size(); i++) {
            Integer value = sensorData.get(i);
            if (value == null) {
                if (nullIndexes.length() > 0) {
                    nullIndexes = nullIndexes + " та ";
                }
                nullIndexes = nullIndexes + i;
            } else {
                sum = sum + value;
            }
        }
        System.out.println("  ⚠️ Пропущено null-елемент на індексі " + nullIndexes
                + " (запобігання NullPointerException при intValue()!)");
        System.out.println("  Сума валідних розпакованих елементів: " + sum);
    }

    public static List<Integer> parseTelemetryStream(String[] rawPackets) {
        List<Integer> result = new ArrayList<>();
        boolean emptyReported = false;
        for (int i = 0; i < rawPackets.length; i++) {
            String packet = rawPackets[i];
            if (packet == null || packet.isBlank()) {
                if (!emptyReported) {
                    System.out.println("  ❌ Порожній або null-пакет відхилено");
                    emptyReported = true;
                }
            } else {
                String clean = packet.trim();
                try {
                    result.add(Integer.parseInt(clean));
                } catch (NumberFormatException e) {
                    System.out.println("  ❌ Пакет '" + clean + "' відхилено (NumberFormatException)");
                }
            }
        }
        return result;
    }

    public static void printExtremesAndStats(List<Integer> validData) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int value : validData) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }
        System.out.println("  Знайдений мінімум: " + min + " | Знайдений максимум: " + max);

        List<Integer> copy = new ArrayList<>(validData);
        copy.remove(Integer.valueOf(-30));
        System.out.println("  Після remove(Integer.valueOf(-30)) (за значенням): " + copy);
    }

    public static void main(String[] args) {
        System.out.println("================ ДОСЛІДЖЕННЯ WRAPPER CLASSES ТА INTEGER CACHE ================");

        System.out.println("[1. ЕКСПЕРИМЕНТ: INTEGER CACHE [-128..127] (== проти .equals())]:");
        inspectIntegerCache(new int[]{-128, 127, 128, 500});

        System.out.println();
        System.out.println("[2. AUTOBOXING / UNBOXING ПІД КАПОТОМ ТА ЗАХИСТ ВІД NULL]:");
        demonstrateAutoboxingUnderTheHood();

        System.out.println();
        System.out.println("[3. ПАРСИНГ РЯДКІВ (Integer.parseInt) ТА ЕКСТРЕМУМИ (MAX_VALUE / MIN_VALUE)]:");
        System.out.println("  Початкові межі пошуку: min = " + Integer.MAX_VALUE
                + " (MAX_VALUE), max = " + Integer.MIN_VALUE + " (MIN_VALUE)");
        String[] rawPackets = {"  145 ", "-30", "ERR_404", "980", "", null, "2147483647", "-85"};
        List<Integer> valid = parseTelemetryStream(rawPackets);
        System.out.println("  Успішно розпізнаний список Integer: " + valid);
        printExtremesAndStats(valid);

        System.out.println("===========================================================================");
    }
}
