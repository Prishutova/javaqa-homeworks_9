public class Radio {


    private int maxCurrentStation;
    private int minCurrentStation = 0;
    private int currentStation = minCurrentStation;
    private int maxCurrentVolume = 100;
    private int minCurrentVolume = 0;
    private int currentVolume = minCurrentVolume;


    public Radio() {

        this.maxCurrentStation = 9;
    }

    public Radio(int stationCount) {

        this.maxCurrentStation = stationCount--;
    }


    public int getMaxCurrentStation() {

        return maxCurrentStation;
    }

    public int getMinCurrentStation() {

        return minCurrentStation;
    }

    public int getCurrentStation() {

        return currentStation;
    }

    //Требования к работе с радиостанциями
    public void setCurrentStation(int newCurrentStation) {
        if (newCurrentStation < minCurrentStation) {
            return;
        }
        if (newCurrentStation > maxCurrentStation) {
            return;
        }
        currentStation = newCurrentStation;
    }

    public void next() {
        if (currentStation < maxCurrentStation) {
            currentStation++;
        } else {
            currentStation = minCurrentStation;
        }
    }

    public void prev() {
        if (currentStation > minCurrentStation) {
            currentStation--;
        } else {
            currentStation = maxCurrentStation;
        }
    }

    //Требования к работе с уровнем громкости звука


    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentVolume(int newCurrentVolume) {
        if (newCurrentVolume < minCurrentVolume) {
            return;
        }
        if (newCurrentVolume > maxCurrentVolume) {
            return;
        }
        currentVolume = newCurrentVolume;
    }

    public void increaseVolume() {
        if (currentVolume < maxCurrentVolume) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > minCurrentVolume) {
            currentVolume--;
        }
    }
}