enum Level {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

class Course {
    private static int createdCount = 0;
    private static final int FIRST_ID = 1001;

    private final int id;
    private final String name;
    private Level level;

    public Course(String name, Level level) {
        createdCount++;
        id = FIRST_ID + createdCount - 1;
        this.name = name;
        this.level = level;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public void changeLevel(Level newLevel) {
        level = newLevel;
    }

    public String getInfo() {
        return id + ": " + name + " (" + level + ")";
    }

    public String getInfo(boolean showId) {
        if (showId) {
            return "course " + getInfo();
        }
        return name + " (" + level + ")";
    }
}

public class StaticFinalEnumBasics {
    public static final int MAX_COURSE_COUNT = 100;

    public static void printCourse(Course course) {
        System.out.println(course.getInfo());
    }

    public static void printCourse(Course course, boolean showId) {
        System.out.println(course.getInfo(showId));
    }

    public static void main(String[] args) {
        Course firstCourse = new Course("Java basics", Level.BEGINNER);
        Course secondCourse = new Course("Algorithms", Level.INTERMEDIATE);

        printCourse(firstCourse);
        printCourse(secondCourse, true);
        System.out.println("created courses = " + Course.getCreatedCount());
        System.out.println("max courses = " + MAX_COURSE_COUNT);

        firstCourse.changeLevel(Level.INTERMEDIATE);
        System.out.println("after level change:");
        printCourse(firstCourse);
    }
}
