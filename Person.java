public class Person implements Payable, Comparable<Person>
{
    private final int id;
    private static int nextId = 1;
    private String name;
    private String surname;

    public void setName(String name){
        this.name = name;
    }
    public void setSurname(String surname){
        this.surname = surname;
    }
    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }
    public int getId(){
        return id;
    }
    @Override
    public String toString(){
        return id + ". " + name + " " + surname;
    }
    @Override
    public double getPaymentAmount(){
        return 0.00;
    }
    public Person(){
        this.id = nextId++;
    }
    public Person(String name, String surname){
        this.name = name;
        this.surname = surname;
        id = nextId++;
    }
    public String getPosition(){
        return "Student";
    }
    @Override
    public int compareTo(Person o) {
        return Double.compare(this.getPaymentAmount(), o.getPaymentAmount());
    }
}
