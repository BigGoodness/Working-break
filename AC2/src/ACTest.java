import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ACTest {

    AC myAC;

    @BeforeEach
    void setUp(){
        myAC = new AC();
    }

    @Test
    void testThatACexists(){
        myAC = new AC();
        assertNotNull(myAC);
    }

    @Test
    void myACExists_acIsOFfTest(){
        assertTrue(myAC.isOff());
    }

    @Test
    void myACIsOff_WhenTurnedOn_ACIsOnTest() {
        assertTrue(myAC.isOff());
        myAC.turnOnAC();
        assertFalse(myAC.isOff());
    }

    @Test
    void myACIsOn_WhenTurnedOn_ACIsOnTest() {
        assertFalse(myAC.isOff());
        myAC.turnOnAC();
        assertTrue(myAC.isOff());
    }

    @Test
    void myACIsOn_WhenTurnedOff_ACShouldBeOffTest(){
        myAC.turnOnAC();
        assertFalse(myAC.isOff());
        myAC.turnOffAC();
        assertTrue(myAC.isOff());
    }

    @Test
    void myACIsOn_increaseTemperature_TemperatureIncreaseBy1Deg(){
        myAC.turnOnAC();
        assertFalse(myAC.isOff());
        myAC.increaseTemperature();
        assertEquals(25, myAC.getTemperature());
    }

    @Test
    void myACIsOff_increaseTemperature_TemperatureShouldBe24Deg(){
        assertTrue(myAC.isOff());
        myAC.increaseTemperature();
        assertEquals(24, myAC.getTemperature());
    }

    @Test
    void myACIsOff_increaseTemperature_TemperatureShouldNotIncrease(){
        assertTrue(myAC.isOff());
        myAC.increaseTemperature();
        assertEquals(-1, myAC.getTemperature());
    }

    @Test
    void temperatureIs24Deg_increaseTemperature7times_TemperatureShouldNotExceed30Deg(){
        myAC.turnOnAC();
        for(int counter = 0; counter < 7; counter++){myAC.increaseTemperature(); }
        assertEquals(30, myAC.getTemperature());
    }

    @Test
    void myACisOFF_decreaseTemperature_TemperatureShouldNotDecrease(){
        myAC.turnOffAC();
        assertTrue(myAC.isOff());
        myAC.decreaseTemperature();
        assertEquals(0, myAC.getTemperature());
    }

    @Test
    void temperatureIs24Deg_DecreaseTemperature_temperatureShouldDecreaseBy1Deg(){
        myAC.turnOnAC();
        myAC.decreaseTemperature();
        assertEquals(23, myAC.getTemperature());
    }

    @Test
    void temperatureIs24Deg_DecreaseTemperature_TemperatureShouldNotGoBelow16()     {

        myAC.turnOnAC();
        for (int count = 0; count < 9; count++) {myAC.decreaseTemperature();}
        assertEquals(16, myAC.getTemperature());
        }
}