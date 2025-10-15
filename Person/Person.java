package Person;

public class Person {
    
    private String firstName;
    private String lastName;
    private int age;

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if(age > 0  || age < 100 )
        {
            this.age = 0;
        }
        this.age = age;
    }

    public Boolean isTeen()
    {
        if(age > 12 && age < 20)
        {
            return true;
        }
        else{
            return false;
        }
    }

    public String getFullName()
    {
        if(firstName == "" && lastName == "")
        {
            return null;
        }

        else if(firstName == this.firstName && lastName.isEmpty())
        {
            return firstName;
        }

        else if(firstName.isEmpty() && lastName == this.lastName)
        {
            return lastName;
        }
        else{
            return firstName + " " +lastName;
        }
    }

    
}
