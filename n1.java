
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class n1 {
    public static void main(String[] args) {
        String developerLastName = "Кузнецов";
        Calendar calendar = Calendar.getInstance();
        calendar.set(2025, Calendar.NOVEMBER, 7, 10, 00, 0);
        Date dateReceived = calendar.getTime();
        Date dateSubmitted = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("dd MMMM yyyy, HH:mm:ss");
        System.out.println("Фамилия разработчика: " + developerLastName);
        System.out.println("Дата и время получения: " + formatter.format(dateReceived));
        System.out.println("Дата и время сдачи: " + formatter.format(dateSubmitted));
    }
}

