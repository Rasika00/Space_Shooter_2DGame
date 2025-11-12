import javax.sound.sampled.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private static Map<String, Clip> sounds = new HashMap<>();

    public static void loadSounds() {
        sounds.put("shoot", loadClip("assets/shoot.wav"));
        sounds.put("explosion", loadClip("assets/explosion.wav"));
        sounds.put("gameover", loadClip("assets/gameover.wav"));
        sounds.put("menu_music", loadClip("assets/menu_music.wav"));
    }

    private static Clip loadClip(String path) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(path));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            return clip;
        } catch (Exception e) {
            System.err.println("Could not load sound: " + path);
            return null;
        }
    }

    public static void playSound(String key) {
        Clip clip = sounds.get(key);
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public static void loopSound(String key) {
    Clip clip = sounds.get(key);
        if (clip != null) {
         clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public static void stopSound(String key) {
    Clip clip = sounds.get(key);
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }
}