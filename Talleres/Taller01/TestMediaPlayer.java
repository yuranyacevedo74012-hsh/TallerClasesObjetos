package Talleres.Taller01;

public class TestMediaPlayer {

    public static void main(String[] args) {

        MediaPlayer player = new MediaPlayer();

        System.out.println("Initial volume: " + player.getVolume());
        System.out.println("Playing: " + player.isPlaying());

        System.out.println();

        System.out.println("Increase volume: " + player.increaseVolume());
        System.out.println("Volume: " + player.getVolume());

        System.out.println("Decrease volume: " + player.decreaseVolume());
        System.out.println("Volume: " + player.getVolume());

        System.out.println();

        System.out.println("Start playback: " + player.play());
        System.out.println("Playing: " + player.isPlaying());

        System.out.println("Stop playback: " + player.stop());
        System.out.println("Playing: " + player.isPlaying());

        System.out.println();

        for (int i = 0; i < 20; i++) {
            player.increaseVolume();
        }

        System.out.println("Volume after reaching maximum: " + player.getVolume());
        System.out.println("Try to increase above 100: "
                + player.increaseVolume());

        for (int i = 0; i < 20; i++) {
            player.decreaseVolume();
        }

        System.out.println("Volume after reaching minimum: " + player.getVolume());
        System.out.println("Try to decrease below 0: "
                + player.decreaseVolume());
    }
}
