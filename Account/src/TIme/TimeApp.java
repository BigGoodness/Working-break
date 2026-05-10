package BankAccount;

public class TimeApp {

    public static void main (String [] args){
        Time time = new Time(13, 24, 56);

//        System.out.println(time);
//        System.out.println(time.toStandardFormat());
        //       System.out.println(time.getHours());

        time.setHours(22);
        System.out.println(time);

        try{
            Time time1 = new Time(56, 24, 56);

            //time.setHours(26);
            System.out.println(time1);
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Welcome");

        System.out.println(time);



    }
}