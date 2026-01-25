package ru.netology.oop.smarthome;

public class Radio {

    private int currentStationNumber;
    private int correntVolume;
    private int countStations;

    public Radio() {
        this.countStations = 10;
    }

    public Radio(int countStations) {
        if (countStations > 0) {
            this.countStations = countStations;
        } else  {
            this.countStations = 10;
        }
    }

    public int getCountStations() {
        return countStations;
    }

    public int getCurrentStationNumber() {
        return currentStationNumber;
    }

    public void setCurrentStationNumber(int currentStationNumber) {
        if (currentStationNumber >= 0 && currentStationNumber < countStations) {
            this.currentStationNumber = currentStationNumber;
        }
    }

    public void next() {
        if (currentStationNumber == countStations - 1) {
            currentStationNumber = 0;
        } else {
            currentStationNumber = currentStationNumber + 1;
        }
    }

    public void prev() {
        if (currentStationNumber == 0) {
            currentStationNumber = countStations - 1;
        } else {
            currentStationNumber = currentStationNumber - 1;
        }
    }

    public int getCorrentVolume() {
        return correntVolume;
    }

    public void setCorrentVolume(int correntVolume) {
        if (correntVolume >= 0 && correntVolume <= 100) {
            this.correntVolume = correntVolume;
        }
    }

    public void increaseVolume() {
        if (correntVolume < 100) {
            correntVolume = correntVolume + 1;
        }
    }

    public void decreaseVolume() {
        if (correntVolume > 0) {
            correntVolume = correntVolume - 1;
        }
    }
}
