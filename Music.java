import java.nio.file.Paths;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
public class Music {
    private MediaPlayer mediaPlayer;

    public void playSong(String fileName){
        if(mediaPlayer != null){
            mediaPlayer.stop();
            mediaPlayer.dispose();

        }
        String uri = Paths.get(fileName).toUri().toString();
        Media media = new Media(uri);
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.setVolume(1);
        mediaPlayer.play();

    }
    public void pause(){
        if(mediaPlayer != null){
            mediaPlayer.pause();

        }
    }
    public void resume() {
        if (mediaPlayer != null){
            mediaPlayer.play();

        }
    }
    public void restart(){
        if (mediaPlayer != null){
            mediaPlayer.seek(Duration.ZERO);
            mediaPlayer.play();
        }
    }
    public void stop(){
        if (mediaPlayer != null){
            mediaPlayer.stop();
        }
    }
    
}
