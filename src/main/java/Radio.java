public class Radio {

    //Требования к работе с радиостанциями
    int currentStation;

    public int getCurrentStation() {
        return currentStation;
    }

    public void setCurrentStation(int newCurrentStation) {
        if (newCurrentStation < 0) {
            return;
        }
        if (newCurrentStation > 9) {
            return;
        }
        currentStation = newCurrentStation;
    }

    public void next() {
        if (currentStation < 9) {
            currentStation ++;
        } else currentStation = 0;
    }

    public void prev() {
        if (currentStation > 0) {
            currentStation --;
        } else currentStation = 9;
    }

    //Требования к работе с уровнем громкости звука
    int currentVolume;

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentVolume(int newCurrenVolume) {
        if (newCurrenVolume < 0) {
            return;
        }
        if (newCurrenVolume > 100) {
            return;
        }
        currentVolume = newCurrenVolume;
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume ++;
        }
    }
        public void decreaseVolume() {
            if (currentVolume > 0) {
                currentVolume --;
            }
        }
    }


