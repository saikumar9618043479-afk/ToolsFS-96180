package com.nt.main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;


public class AppTest {

    @Test
    public void testWithPositives() {
    	App app = new App();
    	 int excepted=300;
    	 int actual = app.Sum(100, 200);
        assertEquals(excepted, actual);
    }
    @Test
    public void testWithNegatives() {
    	App app = new App();
    	 int excepted=-300;
    	 int actual = app.Sum(-100, -200);
        assertEquals(excepted, actual);
    }
    @Test
    public void testWithMixedValues() {
    	App app = new App();
    	 int excepted=100;
    	 int actual = app.Sum(-100, 200);
        assertEquals(excepted, actual);
    }
    @Test
    public void testWithPositives1() {
    	App app = new App();
    	 int excepted=300;
    	 int actual = app.substraction(100, 200);
        assertEquals(excepted, actual);
    }
    @Test
    public void testWithNegatives1() {
    	App app = new App();
    	 int excepted=-300;
    	 int actual = app.substraction(-100, -200);
        assertEquals(excepted, actual);
    }
    @Test
    public void testWithMixedValues1() {
    	App app = new App();
    	 int excepted=100;
    	 int actual = app.substraction(-100, 200);
        assertEquals(excepted, actual);
    }

}
