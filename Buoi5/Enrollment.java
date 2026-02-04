package Buoi5;
import java.util.ArrayList;

public class Enrollment {
    Student stu;
    ArrayList<Course> list_courses;
    public Enrollment ( Student _stu) {
        this.stu = _stu;
        this.list_courses = new ArrayList<>();
    }

    public void addCourse(Course i) {
        this.list_courses.add(i);
    }

    public double Sum_Price() {
        double sum = 0;
        for (Course i : list_courses) {
            sum += i.tuition;
        }
        return sum;
    }

    public void ShowInfo() {
        System.out.println("Thong tin khoa hoc : ");
        stu.ShowInfo();
        for(Course i : list_courses) {
            i.ShowInfo();
        }
        System.out.println("Tong tien cua cac khoa hoc : " + Sum_Price());
    }
}
