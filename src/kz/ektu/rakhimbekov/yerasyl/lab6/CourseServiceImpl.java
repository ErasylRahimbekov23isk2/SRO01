package kz.ektu.rakhimbekov.yerasyl.lab6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CourseServiceImpl implements CourseService {

    @Override
    public List<Course> findCoursesByCategory(List<Course> courses, String category) {
        if (courses == null || category == null) return new ArrayList<>();
        return courses.stream()
                .filter(c -> c.getCategory().equalsIgnoreCase(category))
                .sorted(Comparator.comparingInt(Course::getDurationHours))
                .collect(Collectors.toList());
    }

    @Override
    public List<Course> findCoursesByLevel(List<Course> courses, String level) {
        if (courses == null || level == null) return new ArrayList<>();
        return courses.stream()
                .filter(c -> c.getLevel().equalsIgnoreCase(level))
                .sorted(Comparator.comparingInt(Course::getDurationHours))
                .collect(Collectors.toList());
    }

    @Override
    public List<Course> findCoursesByDuration(List<Course> courses, int minHours, int maxHours) {
        if (courses == null) return new ArrayList<>();
        return courses.stream()
                .filter(c -> c.getDurationHours() >= minHours && c.getDurationHours() <= maxHours)
                .sorted(Comparator.comparingInt(Course::getDurationHours))
                .collect(Collectors.toList());
    }
}
