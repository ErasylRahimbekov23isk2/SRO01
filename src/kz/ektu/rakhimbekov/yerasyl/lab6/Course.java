package kz.ektu.rakhimbekov.yerasyl.lab6;

public class Course {
    private String courseId;
    private String courseName;
    private String instructor;
    private String category;
    private int durationHours;
    private double price;
    private String level;
    private boolean isActive;

    public Course(String courseId, String courseName, String instructor, String category,
                  int durationHours, double price, String level, boolean isActive) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.category = category;
        this.durationHours = durationHours;
        this.price = price;
        this.level = level;
        this.isActive = isActive;
    }

    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }
    public String getCategory() { return category; }
    public int getDurationHours() { return durationHours; }
    public double getPrice() { return price; }
    public String getLevel() { return level; }
    public boolean isActive() { return isActive; }

    @Override
    public String toString() {
        return courseName + " (" + category + ", " + level + ", " + durationHours + "h)";
    }
}
