package BankAccount;

public class AttendanceApp {

    public static void main (String[] args){

        //Time time = new Time (12, 13, 14);

        Attendance attendance = new Attendance("Chidera", "Akude", new Time(8, 45, 32));

        System.out.println(attendance);

    }
}