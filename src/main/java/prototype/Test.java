package prototype;

import java.time.Instant;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        Instant start1 = Instant.now();
        Resume prototype = new Resume(
            "Иванов Иван Иванович",
            "Senior Java Developer",
            List.of("Код писат", "Кофа пит", "Мит проводит", "Плакат из-за джун")
        );
        System.out.println("Время создания прототипа: " + (Instant.now().toEpochMilli() - start1.toEpochMilli()) + " мс");

        Instant start2 = Instant.now();
        Resume junior = prototype.clone("Петров Петр Сидорович", "Junior Java Developer");
        System.out.println("Время создания джуна: " + (Instant.now().toEpochMilli() - start2.toEpochMilli()) + " мс");

        Instant start3 = Instant.now();
        Resume middle = prototype.clone("Пупкин Василий Степанович", "Middle Java Developer");
        System.out.println("Время создания мидла: " + (Instant.now().toEpochMilli() - start3.toEpochMilli()) + " мс");

        Instant start4 = Instant.now();
        Resume senior = prototype.clone("Помидоров Иван Сергеевич", "Senior Java Developer");
        System.out.println("Время создания сеньора: " + (Instant.now().toEpochMilli() - start4.toEpochMilli()) + " мс");
    }
}
