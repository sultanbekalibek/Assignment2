import java.util.ArrayList;
import java.util.Collections;

import models.Employee;
import models.Person;
import models.Student;

public class MyApplication {

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(
                    "%s earns %.2f tenge%n",
                    p.toString(),
                    p.getPaymentAmount()
            );
        }
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Cristiano", "Ronaldo", "Director", 123456789.78);
        Employee e2 = new Employee("Leo", "Messi", "cleaner", 50000.00);

        Student s1 = new Student("Neymar", "Jr", 2.5);
        Student s2 = new Student("Sultanbek", "Alibek", 3.2);

        ArrayList<Person> people = new ArrayList<>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);

        Collections.sort(people);

        printData(people);
    }
}
