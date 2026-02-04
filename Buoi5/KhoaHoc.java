package Buoi5;

public class KhoaHoc {
    public static void main(String[] args) {
        Course cr1 = new Course("Tieng Anh", 5000, 90);
        Course cr2 = new Course("Tieng Han", 4000, 90);
        Student sv1 = new Student("Nguyen Van A", 111 , "abc@gmail.com");

        Enrollment enr = new Enrollment(sv1);



        enr.addCourse(cr2);
        enr.addCourse(cr1);


        enr.ShowInfo();

        
    }
}
