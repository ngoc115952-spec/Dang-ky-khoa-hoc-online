package Buoi5;

public class Student {
    String name;
    int id;
    String email;

    public Student(String _name, int _id, String _email) {
        this.name = _name;
        this.id = _id;
        this.email = _email;
    }
    public void ShowInfo() {
        System.out.println("Thong tin sinh vien");
        System.out.println("Ten cua sinh vien : " + this.name);
        System.out.println("Id sinh vien : " + this.id);
        System.out.println("Email sinh vien : " + this.email);
    }
}
