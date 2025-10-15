package Person;

public class Main {
    public static void main(String[] args) {
        Person person = new Person();
        person.setFirstName(" ");
        person.setLastName("");
        person.setAge(10);

        System.out.println("Name: "+person.getFullName());
        System.out.println("Age: "+person.getAge());
        System.out.println("Teen: "+person.isTeen());

        person.setFirstName("Savya");
        person.setLastName("Sapkota");
        person.setAge(24);

        System.out.println("Name: "+person.getFullName());
        System.out.println("Age: "+person.getAge());
        System.out.println("Teen: "+person.isTeen());

        person.setFirstName("Sahana");
        person.setLastName("Shakya");
        person.setAge(15);

        System.out.println("Name: "+person.getFullName());
        System.out.println("Age: "+person.getAge());
        System.out.println("Teen: "+person.isTeen());
    }

    
}
