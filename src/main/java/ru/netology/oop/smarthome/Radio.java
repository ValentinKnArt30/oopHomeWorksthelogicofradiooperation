package ru.netology.oop.smarthome;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Radio {

    private int currentStationNumber;
    private int currentVolume;
    private int countStations = 10;

    public Radio(int countStations) {
        if (countStations > 0) {
            this.countStations = countStations;
        }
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
            currentStationNumber++;
        }
    }

    public void prev() {
        if (currentStationNumber == 0) {
            currentStationNumber = countStations - 1;
        } else {
            currentStationNumber--;
        }
    }

    public void setCurrentVolume(int currentVolume) {
        if (currentVolume >= 0 && currentVolume <= 100) {
            this.currentVolume = currentVolume;
        }
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume--;
        }
    }
}