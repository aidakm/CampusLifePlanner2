// Суперкласс
class PlanItem {
    protected String title;
    protected int daysUntil;
    protected int estimatedMinutes;
    protected boolean completed;

    public PlanItem(String title, int daysUntil, int estimatedMinutes) {
        this.title = title;
        this.daysUntil = daysUntil;
        this.estimatedMinutes = estimatedMinutes;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysUntil() {
        return daysUntil;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }

    public String toString() {
        return title + " (due in " + daysUntil + " days, " + estimatedMinutes + " min) - " +
                (completed ? "Completed" : "Not completed");
    }
}

// Подкласс Assignment
class Assignment extends PlanItem {
    private String courseName;

    public Assignment(String title, String courseName, int daysUntil, int estimatedMinutes) {
        super(title, daysUntil, estimatedMinutes);
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }

    @Override
    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }

    @Override
    public String toString() {
        return "ASSIGNMENT: " + title + " for " + courseName + " (due in " + daysUntil + " days, " +
                estimatedMinutes + " min) - " + (completed ? "DONE" : "Pending") +
                (isUrgent() ? " URGENT!" : "");
    }
}

// Подкласс ExamPreparation
class ExamPreparation extends PlanItem {
    private String subject;
    private int chaptersToCover;

    public ExamPreparation(String subject, int chaptersToCover, int daysUntil, int estimatedMinutes) {
        super("Exam: " + subject, daysUntil, estimatedMinutes);
        this.subject = subject;
        this.chaptersToCover = chaptersToCover;
    }

    public String getSubject() {
        return subject;
    }

    public int getChaptersToCover() {
        return chaptersToCover;
    }

    @Override
    public boolean isUrgent() {
        return daysUntil <= 3 && !completed;
    }

    @Override
    public String toString() {
        return "EXAM PREP: " + subject + " (" + chaptersToCover + " chapters, " + daysUntil +
                " days left, " + estimatedMinutes + " min needed) - " +
                (completed ? "READY" : "Need to study") +
                (isUrgent() ? " CRITICAL!" : "");
    }
}

// Подкласс ClubEvent
class ClubEvent extends PlanItem {
    private String location;
    private boolean requiresRegistration;

    public ClubEvent(String title, String location, boolean requiresRegistration, int daysUntil, int estimatedMinutes) {
        super(title, daysUntil, estimatedMinutes);
        this.location = location;
        this.requiresRegistration = requiresRegistration;
    }

    public String getLocation() {
        return location;
    }

    public boolean requiresRegistration() {
        return requiresRegistration;
    }

    @Override
    public boolean isUrgent() {
        return daysUntil == 0 && !completed;
    }

    @Override
    public String toString() {
        return "CLUB EVENT: " + title + " at " + location + " (in " + daysUntil + " days, " +
                estimatedMinutes + " min) - " + (requiresRegistration ? "Register now! " : "") +
                (completed ? "Attended" : "Upcoming") +
                (isUrgent() ? " TODAY!" : "");
    }
}

// Класс Course (из предыдущего задания)
class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }
    public String getName() {
        return name;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    public String toString() {
        return "Course: " + name + " (" + credits + " credits) - " + instructor;
    }
}

// Класс StudySession (из предыдущего задания)
class StudySession {
    private Course course;
    private int minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() {
        return course;
    }

    public int getMinutes() {
        return minutes;
    }

    public double hours() {
        return minutes / 60.0;
    }

    public String toString() {
        return "Study: " + course.getName() + " for " + minutes + " minutes";
    }
}

// Главный класс с методом main
public class CampusLifePlanner2 {
    public static void main(String[] args) {
        System.out.println("Campus Life Planner 2.0 - With Hierarchy");

        // Создаем курсы (для совместимости со старым кодом)
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course discreteMath = new Course("Discrete Math", "Prof. Smith", 3);
        Course english = new Course("English", "Dr. Brown", 3);

        // Создаем Study Sessions (для совместимости)
        StudySession[] studySessions = {
                new StudySession(oop, 90),
                new StudySession(oop, 60),
                new StudySession(discreteMath, 120),
                new StudySession(english, 75)
        };

        System.out.println("\n--- STUDY SESSIONS ---");
        for (StudySession session : studySessions) {
            System.out.println(session);
        }

        // СОЗДАЕМ РАЗНЫЕ ТИПЫ PLAN ITEMS
        System.out.println("\n--- CREATING PLAN ITEMS (MIXED TYPES) ---");

        // Создаем массив базового типа PlanItem с разными подклассами
        PlanItem[] items = {
                new Assignment("Lab 2", "OOP", 1, 180),
                new Assignment("Homework 3", "Discrete Math", 5, 120),
                new Assignment("Essay", "English", 3, 240),
                new ExamPreparation("Math Final", 5, 2, 300),
                new ExamPreparation("Physics Midterm", 3, 7, 240),
                new ClubEvent("Hackathon", "CS Building", true, 0, 480),
                new ClubEvent("Movie Night", "Student Center", false, 4, 120),
                new ExamPreparation("English Test", 2, 3, 180)
        };

        // Выводим все элементы (полиморфизм - каждый тип выводится по-своему)
        System.out.println("\n--- ALL PLAN ITEMS (BEFORE COMPLETION) ---");
        for (int i = 0; i < items.length; i++) {
            System.out.println((i+1) + ". " + items[i]);
        }

        // Подсчет общего времени
        System.out.println("\n--- SUMMARY STATISTICS ---");
        int totalMinutes = 0;
        int urgentCount = 0;

        for (PlanItem item : items) {
            totalMinutes += item.getEstimatedMinutes();
            if (item.isUrgent()) {
                urgentCount++;
            }
        }

        System.out.println("Total estimated time: " + totalMinutes + " minutes (" +
                (totalMinutes/60) + " hours " + (totalMinutes%60) + " min)");
        System.out.println("Urgent items: " + urgentCount);

        // Находим самую срочную активность
        System.out.println("\n--- MOST URGENT ACTIVITIES ---");
        int minDays = Integer.MAX_VALUE;
        for (PlanItem item : items) {
            if (!item.isCompleted() && item.getDaysUntil() < minDays) {
                minDays = item.getDaysUntil();
            }
        }

        for (PlanItem item : items) {
            if (!item.isCompleted() && item.getDaysUntil() == minDays) {
                System.out.println("URGENT: " + item.
                        getTitle() + " (" + item.getDaysUntil() + " days left)");
            }
        }

        // Маркируем одно задание как выполненное
        System.out.println("\n--- MARKING ASSIGNMENT AS COMPLETED ---");
        System.out.println("Before: " + items[0]);
        items[0].markCompleted();
        System.out.println("After:  " + items[0]);

        // Показываем обновленные ургентные задачи
        System.out.println("\n--- UPDATED URGENT STATUS ---");
        for (PlanItem item : items) {
            if (item.isUrgent()) {
                System.out.println("URGENT: " + item);
            }
        }

        // Считаем оставшееся время после выполнения
        System.out.println("\n--- REMAINING TIME AFTER COMPLETION ---");
        int remainingMinutes = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                remainingMinutes += item.getEstimatedMinutes();
            }
        }
        System.out.println("Remaining study time: " + remainingMinutes + " minutes (" +
                (remainingMinutes/60) + " hours " + (remainingMinutes%60) + " min)");

        // Демонстрация полиморфизма через вызов isUrgent()
        System.out.println("\n--- POLYMORPHISM DEMONSTRATION ---");
        System.out.println("Different urgency rules for each type:");
        for (PlanItem item : items) {
            System.out.println(item.getTitle() + ": urgent? " + item.isUrgent() +
                    " (days left: " + item.getDaysUntil() + ")");
        }

        System.out.println("Program completed successfully");
    }
}
