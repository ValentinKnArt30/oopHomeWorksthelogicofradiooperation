package ru.netology.oop.smarthome;

public class Radio {

    private int currentStationNumber;
    private int correntVolume;

    public int getCurrentStationNumber() {
        return currentStationNumber;
    }

    public void setCurrentStationNumber(int stationNumber) {
        if (stationNumber >= 0 && stationNumber <= 9) {
            currentStationNumber = stationNumber;
        }
    }

    public void next() {
        if (currentStationNumber == 9) {
            currentStationNumber = 0;
        } else {
            currentStationNumber = currentStationNumber + 1;
        }
    }

    public void prev() {
        if (currentStationNumber == 0) {
            currentStationNumber = 9;
        } else {
            currentStationNumber = currentStationNumber - 1;
        }
    }

    public int getCorrentVolume() {
        return correntVolume;
    }

    public void setCorrentVolume(int Volume) {
        if (Volume >= 0 && Volume <= 100) {
            correntVolume = Volume;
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
