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