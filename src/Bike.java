public class Bike {

    private boolean bikeIsOn = true;
    private int speed = 0;



    public boolean isOn() {

        return this.bikeIsOn ;
    }

    public void turnOn(){
        bikeIsOn =  true;
    }

    public void turnOff(){
        bikeIsOn =  false;
    }

    public void accelerate(){
        speed += getGear();
    }

    public void decelerate(){
        speed -= getGear();
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getGear() {
        int speed = getSpeed();
        if (speed >= 0 && speed <= 20){
            return 1;
        }
        else if (speed >= 20 && speed <= 30){
            return 2;
        }
        else if (speed >= 30 && speed <= 40){
            return 3;
        }
        else{
            return 4;
        }
    }


    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
