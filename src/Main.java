import org.school.model.*;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Person s1 = new Student("Henry", "Williams", GradeLevel.JUNIOR);
        Person s2 = new Student("Yrneh", "Smailliw", GradeLevel.JUNIOR);
        Person t1 = new Teacher("Eric", "Robertson", Subject.English);

        // ?
        ContactInfo c1 = new ContactInfo("Henry@gmail.com", "317-410-0271");
        ContactInfo c2 = new ContactInfo("Yrneh@gmail.com", "317-214-8587");
        ContactInfo c3 = new ContactInfo("Eric@gmail.com", "317-468-0423");
        System.out.println(c1.email() + " " + c1.phone());
        System.out.println(c2.email() + " " + c2.phone());
        System.out.println(c3.email() + " " + c3.phone());

        Enrollment e1 = new Enrollment(s1, Status.ACTIVE, LocalDate.now());
        Enrollment e2 = new Enrollment(s2, Status.ACTIVE, LocalDate.now());
        Enrollment e3 = new Enrollment(t1, Status.ACTIVE, LocalDate.now());
        System.out.println(e1.summary());
        System.out.println(e2.summary());
        System.out.println(e3.summary());
    }
}