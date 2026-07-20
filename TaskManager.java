import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Изучить команды Git");
        tasks.add("Сделать первый коммит");
        tasks.add("Разобраться с ветками");

        System.out.println("Список текущих задач:");
        for (String task : tasks) {
            System.out.println("- " + task);
        System.out.println(''Вторая версия кода Java'');
        }
    }
}

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Изучить Git");
        tasks.add("Написать код");
        tasks.add("Сделать коммит");

        // Вызываем наш метод фильтрации
        printFilteredTasks(tasks, "Git");
    }

    /**
     * Метод ищет задачи, содержащие ключевое слово
     */
    public static void printFilteredTasks(List<String> tasks, String keyword) {
        System.out.println("--- Поиск задач по слову: " + keyword + " ---");
        for (String task : tasks) {
            if (task.contains(keyword)) {
                System.out.println("Найдено: " + task);
            }
        }
    }
}

public static boolean isPalindrome(String text) {
    String clean = text.replaceAll("[^a-zA-Zа-яА-Я0-9]", "").toLowerCase();
    String reversed = new StringBuilder(clean).reverse().toString();
    return clean.equals(reversed);
}

public class SalaryReport {
    public static void main(String[] args) {
        String employee = "Анна";
        double salary = 4000.0;
        double bonus = 600.0;
        double total = salary + bonus;

        System.out.println("Отчет по зарплате");
        System.out.println("Сотрудник: " + employee);
        System.out.println("Оклад: " + salary);
        System.out.println("Премия: " + bonus);
        System.out.println("Итого к выплате: " + total);
    }
}