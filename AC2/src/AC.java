public class AC {
    private boolean powerOn = false;
    private int temperature = 0;


    public boolean isOff(){
       return powerOn == false;
    }

    public void turnOnAC(){
        powerOn = true;
        temperature = 24;
    }

    public void turnOffAC(){
        powerOn = false;
    }

    public void increaseTemperature(){
        if(!powerOn)return;
        if (temperature == 30) return;
            temperature += 1;

    }

    public int getTemperature(){
        return temperature;
    }

    public void decreaseTemperature(){
        if(!powerOn)return;
        if (temperature == 16) return;
        temperature-=1;
    }
}
