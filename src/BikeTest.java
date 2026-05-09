import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BikeTest {

    Bike myBike;

    @BeforeEach
    void setUp() {
        myBike = new Bike();
    }

    @Test
    void testThatBikeExists(){
        myBike = new Bike();
        assertNotNull(myBike);
    }

    @Test
    void testThatBikeCanTurnOn(){
        myBike.turnOn();
        assertTrue(myBike.isOn());
    }

    @Test
    void testThatBikeCanTurnOff(){
        myBike.turnOff();
        assertFalse(myBike.isOn());
    }

    @Test
    void testThatInitialSpeedIsZero(){
        myBike.turnOff();
        assertEquals(0, myBike.getSpeed());
    }

    @Test
    void testThatBike_AcceleratesIn_GearOne(){
        myBike.turnOn();
        myBike.setSpeed(15);
        myBike.accelerate();
        assertEquals(16, myBike.getSpeed());
    }

    @Test
    void testThatBike_AcceleratesIn_GearTwo(){
        myBike.turnOn();
        myBike.setSpeed(24);
        myBike.accelerate();
        assertEquals(26, myBike.getSpeed());
    }

    @Test
    void testThatBike_AcceleratesIn_GearThree(){
        myBike.isOn();
        myBike.setSpeed(35);
        myBike.accelerate();
        assertEquals(38, myBike.getSpeed());
    }

    @Test
    void testThatBike_AcceleratesIn_GearFour(){
        myBike.isOn();
        myBike.setSpeed(44);
        myBike.accelerate();
        assertEquals(48, myBike.getSpeed());
    }

    @Test
    void testThatBike_DeceleratesIn_GearOne(){
        myBike.isOn();
        myBike.setSpeed(15);
        myBike.decelerate();
        assertEquals(14, myBike.getSpeed());
    }

    @Test
    void testThatBike_DeceleratesIn_GearTwo(){
        myBike.isOn();
        myBike.setSpeed(24);
        myBike.decelerate();
        assertEquals(22, myBike.getSpeed());
    }

    @Test
    void testThatBike_DeceleratesIn_GearThree(){
        myBike.isOn();
        myBike.setSpeed(35);
        myBike.decelerate();
        assertEquals(32, myBike.getSpeed());
    }

    @Test
    void testThatBike_DeceleratesIn_GearFour(){
        myBike.isOn();
        myBike.setSpeed(44);
        myBike.decelerate();
        assertEquals(40, myBike.getSpeed());
    }
}