package kz.ektu.rakhimbekov.yerasyl.lab6;

import java.util.*;
import java.util.stream.Collectors;

public class ResourceServiceImpl implements ResourceService {
    // Хранилище ресурсов (список)
    private final List<Resource> resources = new ArrayList<>();

    @Override
    public boolean addResource(Resource resource) throws IllegalArgumentException {
        if (resource == null) throw new IllegalArgumentException("Ресурс не может быть null");

        // Проверяем, нет ли такого ID
        for (Resource r : resources) {
            if (r.getResourceId().equalsIgnoreCase(resource.getResourceId())) {
                throw new IllegalArgumentException("Ресурс с таким ID уже существует: " + resource.getResourceId());
            }
        }

        resources.add(resource);
        return true;
    }

    @Override
    public boolean updateResourceQuantity(String resourceId, int newQuantity) throws Exception {
        for (Resource r : resources) {
            if (r.getResourceId().equalsIgnoreCase(resourceId)) {
                r.setQuantity(newQuantity);
                return true;
            }
        }
        throw new Exception("Ресурс с ID " + resourceId + " не найден");
    }

    @Override
    public List<Resource> searchByResourceType(String resourceType) {
        if (resourceType == null) return new ArrayList<>();
        return resources.stream()
                .filter(r -> r.getResourceType().equalsIgnoreCase(resourceType))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Integer> getResourceQuantityStatistics() {
        return resources.stream()
                .collect(Collectors.groupingBy(
                        Resource::getResourceType,
                        Collectors.summingInt(Resource::getQuantity)
                ));
    }

    @Override
    public List<Resource> filterResourcesByAvailability(boolean isAvailable) {
        return resources.stream()
                .filter(r -> r.isAvailable() == isAvailable)
                .collect(Collectors.toList());
    }
}
