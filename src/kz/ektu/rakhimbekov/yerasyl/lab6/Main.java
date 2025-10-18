package kz.ektu.rakhimbekov.yerasyl.lab6;

import java.time.LocalDate;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ResourceService service = new ResourceServiceImpl();

        try {
            // Добавляем ресурсы
            service.addResource(new Resource("R01", "Компьютер", "Оборудование", 10,
                    LocalDate.of(2023, 3, 12), "TechCorp", true));
            service.addResource(new Resource("R02", "Проектор", "Оборудование", 5,
                    LocalDate.of(2024, 1, 20), "VisionTech", true));
            service.addResource(new Resource("R03", "Лицензия Windows", "Программное обеспечение", 50,
                    LocalDate.of(2022, 9, 10), "Microsoft", false));

            // Пробуем добавить дубликат
            try {
                service.addResource(new Resource("R01", "Монитор", "Оборудование", 7,
                        LocalDate.of(2024, 5, 14), "Samsung", true));
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Ошибка при добавлении: " + e.getMessage());
            }

            // Обновляем количество
            service.updateResourceQuantity("R02", 8);

            // Пробуем обновить несуществующий ресурс
            try {
                service.updateResourceQuantity("R99", 10);
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка обновления: " + e.getMessage());
            }

            // Поиск по типу
            System.out.println("\n🔹 Ресурсы типа 'Оборудование':");
            service.searchByResourceType("Оборудование").forEach(System.out::println);

            // Статистика по типам
            System.out.println("\n📊 Статистика по количеству ресурсов:");
            Map<String, Integer> stats = service.getResourceQuantityStatistics();
            stats.forEach((type, qty) -> System.out.println(type + ": " + qty));

            // Фильтрация по доступности
            System.out.println("\n✅ Доступные ресурсы:");
            service.filterResourcesByAvailability(true).forEach(System.out::println);

            System.out.println("\n🚫 Недоступные ресурсы:");
            service.filterResourcesByAvailability(false).forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
