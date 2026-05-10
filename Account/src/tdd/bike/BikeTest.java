package tdd.bike;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BikeTest {

    Bike myBike;

    Bike bike = new Bike();

    @Test
    void testThatBikeExists(){
        myBike = new Bike();
        assertNotNull(myBike);
    }
}