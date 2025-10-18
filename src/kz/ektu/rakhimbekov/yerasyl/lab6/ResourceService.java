package kz.ektu.rakhimbekov.yerasyl.lab6;

import java.util.List;
import java.util.Map;

public interface ResourceService {
    // Добавление ресурса в систему (проверяет уникальность ID)
    boolean addResource(Resource resource) throws IllegalArgumentException;

    // Обновление количества ресурсов (если ресурс существует)
    boolean updateResourceQuantity(String resourceId, int newQuantity) throws Exception;

    // Поиск ресурсов по типу
    List<Resource> searchByResourceType(String resourceType);

    // Получение статистики по количеству ресурсов
    Map<String, Integer> getResourceQuantityStatistics();

    // Фильтрация ресурсов по доступности
    List<Resource> filterResourcesByAvailability(boolean isAvailable);
}
