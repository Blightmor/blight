import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class practice13 {
    public static void main(String[] args) {
        System.out.println("================ 🎓 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");

        String name = "Олександр Коваленко";
        StudentGradeBook book = new StudentGradeBook(name);
        System.out.println("Студент: " + name);

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)) {
            System.out.println("  ⚠️ Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println();
        System.out.println("--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.printf("  • Середній бал:      %.2f%n", book.getAverageGrade());
        String best = book.getBestSubject();
        System.out.println("  • Найкращий предмет: " + best + " (" + book.getGrade(best) + ")");
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        System.out.println();
        System.out.println("--- Очищення нескладених предметів (< 60) через Iterator ---");
        ArrayList<String> failing = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : book.getGradesCopy().entrySet()) {
            if (entry.getValue() < 60) {
                failing.add(entry.getKey());
            }
        }
        int removed = book.removeFailingSubjects(60);
        System.out.println("  🗑️ Видалено предметів: " + removed + " (" + String.join(", ", failing) + ")");
        System.out.println("  • Залишилось предметів: " + book.getGradesCopy().size());
        System.out.printf("  • Новий середній бал:   %.2f%n", book.getAverageGrade());

        System.out.println();
        System.out.println("--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("  Розмір copy після clear(): " + copy.size()
                + " | Розмір у журналі: " + book.getGradesCopy().size() + " ✅");
        System.out.println("================================================================");
    }
}

class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject != null && !subject.isBlank() && score >= 0 && score <= 100) {
            grades.put(subject, score);
            return true;
        }
        return false;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int score : grades.values()) {
            sum = sum + score;
        }
        return (double) sum / grades.size();
    }

    public String getBestSubject() {
        String best = "Немає";
        int bestScore = -1;
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > bestScore) {
                bestScore = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    public int removeFailingSubjects(int minPassScore) {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = grades.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() < minPassScore) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}
