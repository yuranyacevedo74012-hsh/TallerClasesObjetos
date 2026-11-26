package Talleres.Taller01;

public class MediaPlayer {

    private int volume;
    private boolean playing;

    public MediaPlayer() {
        volume = 50;
        playing = false;
    }

    public int getVolume() {
        return volume;
    }

    public boolean isPlaying() {
        return playing;
    }

    public boolean increaseVolume() {
        if (volume < 100) {
            volume += 5;
            return true;
        }

        return false;
    }

    public boolean decreaseVolume() {
        if (volume > 0) {
            volume -= 5;
            return true;
        }

        return false;
    }

    public boolean play() {
        playing = true;
        return true;
    }

    public boolean stop() {
        playing = false;
        return true;
    }
}