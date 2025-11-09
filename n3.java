import java.util.Calendar;

public class n3 {
    public static void main(String[] args) {
        Calendar studentBirthDate = Calendar.getInstance();
        studentBirthDate.set(2005, Calendar.AUGUST, 29);
        Student student = new Student("Кузнецов Петр", "УИБО-03-23", studentBirthDate);
        System.out.println(student);
        System.out.println("SHORT: " + student.getBirthDateFormatted("short"));
        System.out.println("MEDIUM: " + student.getBirthDateFormatted("medium"));
        System.out.println("FULL: " + student.getBirthDateFormatted("full"));
    }
}