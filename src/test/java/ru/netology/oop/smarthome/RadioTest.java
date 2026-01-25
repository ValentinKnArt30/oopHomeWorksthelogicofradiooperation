package ru.netology.oop.smarthome;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test
    public void shouldSetCountStatiosFromRadio() {
        Radio radio = new Radio(15);

        int expected = 15;
        int actual = radio.getCountStations();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetDefaultStations() {
        Radio radio = new Radio(0);

        int expected = 10;
        int actual = radio.getCountStations();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetFromNegativeNumberFromStations() {
        Radio radio = new Radio(-6);

        int expected = 10;
        int actual = radio.getCountStations();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentStationNumber() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(6);

        int expected = 6;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldTheValueBeSetToLessThan0() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(-1);

        int expected = 0;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldTheValueBeSetToGreaterThan9() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(10);

        int expected = 0;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchNextStations() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(1);
        radio.next();

        int expected = 2;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchPreviousStations() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(2);
        radio.prev();

        int expected = 1;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchFrom9To0() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(9);
        radio.next();

        int expected = 0;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchFrom0To9() {
        Radio radio = new Radio();
        radio.setCurrentStationNumber(0);
        radio.prev();

        int expected = 9;
        int actual = radio.getCurrentStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldIncreaseVolume() {
        Radio radio = new Radio();
        radio.setCorrentVolume(48);
        radio.increaseVolume();

        int expected = 49;
        int actual = radio.getCorrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldDecreaseVolume() {
        Radio radio = new Radio();
        radio.setCorrentVolume(75);
        radio.decreaseVolume();

        int expected = 74;
        int actual = radio.getCorrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldItExceesTheMax() {
        Radio radio = new Radio();
        radio.setCorrentVolume(100);
        radio.increaseVolume();

        int expected = 100;
        int actual = radio.getCorrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldItDecreaseBelowTheMin() {
        Radio radio = new Radio();
        radio.setCorrentVolume(0);
        radio.decreaseVolume();

        int expected = 0;
        int actual = radio.getCorrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldLessThan0() {
        Radio radio = new Radio();
        radio.setCorrentVolume(-1);

        int expected = 0;
        int actual = radio.getCorrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldAboveThan100() {
        Radio radio = new Radio();
        radio.setCorrentVolume(101);

        int expected = 0;
        int actual = radio.getCorrentVolume();

        Assertions.assertEquals(expected, actual);
    }
}

