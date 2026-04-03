package model;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

public class Bgm {

    private Clip clip;

    public Bgm(String rutaCancion) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(rutaCancion).getAbsoluteFile());
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void reproducir() {
        if (clip == null) {
            return;
        }

        clip.loop(Clip.LOOP_CONTINUOUSLY);
        try {
            System.in.read();
        } catch (IOException e) {
            e.printStackTrace();
        }

        detener();
    }

    public void detener() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
    }
}
