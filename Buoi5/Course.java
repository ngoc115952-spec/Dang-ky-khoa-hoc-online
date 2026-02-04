package Buoi5;

public class Course {
    String name;
    double tuition;
    int studydays;

    public Course(String _name, double _tuition, int _studydays) {
        this.name = _name;
        this.tuition = _tuition;
        this.studydays = _studydays;
    }

    public void ShowInfo() {
        System.out.println("Thong tin khoa hoc");
        System.out.println("Ten khoa hoc : " + this.name);
        System.out.println("Hoc phi : " + this.tuition);
        System.out.println("So buoi hoc : " + this.studydays);
    }

}
