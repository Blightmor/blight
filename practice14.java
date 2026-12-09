import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
public class practice14 {
    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removed++;
                    System.out.printf("  🗑️ %-10s Видалено через Iterator.remove(): %s%n",
                            "[" + entry.getKey() + "]", task);
                }
            }
        }
        return removed;
    }

    public static int printBoard(EnumMap<Priority, ArrayList<String>> board) {
        int total = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            System.out.printf("  %-10s (%d шт.): %s%n",
                    "[" + entry.getKey() + "]", entry.getValue().size(), entry.getValue());
            total = total + entry.getValue().size();
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================");

        PriorityBoard priorityBoard = new PriorityBoard();
        priorityBoard.addTask(Priority.LOW, "Оновити README проєкту");
        priorityBoard.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        priorityBoard.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        priorityBoard.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        priorityBoard.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        priorityBoard.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        priorityBoard.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        priorityBoard.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        EnumMap<Priority, ArrayList<String>> board = priorityBoard.getBoard();

        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        int total = printBoard(board);
        System.out.println("  Загальна кількість задач на дошці: " + total);

        System.out.println();
        System.out.println("[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("  ❌ Спроба виконати board.put(null, ...):");
        try {
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println();
        System.out.println("[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = removeCompletedTasks(board);
        System.out.println("  Всього очищено виконаних задач: " + removed);

        System.out.println();
        System.out.println("[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        int left = printBoard(board);
        System.out.println("  Залишилося активних задач: " + left);
        System.out.println("===============================================================================");
    }
}

class PriorityBoard {
    private EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public void addTask(Priority priority, String task) {
        ArrayList<String> list = board.getOrDefault(priority, new ArrayList<>());
        list.add(task);
        board.put(priority, list);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public EnumMap<Priority, ArrayList<String>> getBoard() {
        return board;
    }
}

enum Priority {
    LOW, MEDIUM, HIGH, CRITICAL
}

