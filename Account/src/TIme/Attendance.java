package TIme;

public class Attendance {

    private String firstName;
    private String lastName;
    private Time time;

    public Attendance(String firstName, String lastName, Time time) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.time = time;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Time getTime() {
        return time;
    }

    public String toString(){
        return String.format("First Name: %s%nLast Name: %s%nTime: %s%n", firstName, lastName, time);
    }
}
