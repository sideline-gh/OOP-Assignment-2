import java.util.ArrayList;
import java.util.Collections;

public class Main {
     public static void main(String[] args) {
         ArrayList<Person> people = new ArrayList<>();
         Person person = new Person("Aubrey", "Graham");
         Employee employee = new Employee("Darren", "Watkins", "Vibe-coder", 6.7);
         Student student = new Student("Brad", "Pitt", 2.68);
         Student poorStudent = new Student("Travis", "Scott", 2.66);
         Employee employee2 = new Employee("LeBron", "James", "Businessman", 1234565.0);
         people.add(person);
         people.add(employee);
         people.add(student);
         people.add(poorStudent);
         people.add(employee2);
         Collections.sort(people);
         printData(people);
         System.out.println(poorStudent.compareTo(student));
    }

    public static void printData(Iterable<Person> people) {
        for(Person person : people){
            System.out.println(person.toString() + " earns " + person.getPaymentAmount() + " tenge");
        }
    }
}
