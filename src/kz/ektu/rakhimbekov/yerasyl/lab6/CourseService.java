package kz.ektu.rakhimbekov.yerasyl.lab6;

import java.util.List;

public interface CourseService {
    List<Course> findCoursesByCategory(List<Course> courses, String category);
    List<Course> findCoursesByLevel(List<Course> courses, String level);
    List<Course> findCoursesByDuration(List<Course> courses, int minHours, int maxHours);
}
