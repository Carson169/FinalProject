import java.nio.file.Paths;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public class Music {
    private static MediaPlayer mediaPlayer;
    private static Media media;
    private static Timeline loopWatchdog;
    private String currentSong = "";

    public void playSong(String fileName) {
        if (fileName.equals(currentSong)) {
            return;
        }
        currentSong = fileName;

        if (loopWatchdog != null) {
            loopWatchdog.stop();
        }
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }

        String uri = Paths.get(fileName).toUri().toString();
        media = new Media(uri);
        mediaPlayer = new MediaPlayer(media);

        mediaPlayer.setOnEndOfMedia(() -> {
            mediaPlayer.seek(Duration.ZERO);
            mediaPlayer.play();
        });
        loopWatchdog = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (mediaPlayer != null && mediaPlayer.getTotalDuration() != null) {
                Duration current = mediaPlayer.getCurrentTime();
                Duration total = mediaPlayer.getTotalDuration();
                if (total.greaterThan(Duration.ZERO) && current.greaterThanOrEqualTo(total.subtract(Duration.millis(200)))) {
                    mediaPlayer.seek(Duration.ZERO);
                    mediaPlayer.play();
                }
            }
        }));
        loopWatchdog.setCycleCount(Timeline.INDEFINITE);
        loopWatchdog.play();

        mediaPlayer.setVolume(1.0);
        mediaPlayer.play();
    }
    public void pause() {
        if (mediaPlayer != null) mediaPlayer.pause();
        if (loopWatchdog != null) loopWatchdog.pause();
    }

    public void resume() {
        if (mediaPlayer != null) mediaPlayer.play();
        if (loopWatchdog != null) loopWatchdog.play();
    }

    public void stop() {
        if (loopWatchdog != null) loopWatchdog.stop();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            currentSong = "";
        }
    }
}
