package model;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;

public class SoundManager {
    
    // Method untuk memutar sound effect (sekali main)
    public static void playSound(String fileName) {
        try {
            InputStream is = SoundManager.class.getResourceAsStream(fileName);
            InputStream bufferedIn = new BufferedInputStream(is);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            System.err.println("Error playing sound: " + fileName);
        }
    }

    // Method untuk memutar musik background (looping)
    public static Clip playBackgroundMusic(String fileName) {
        try {
            InputStream is = SoundManager.class.getResourceAsStream(fileName);
            InputStream bufferedIn = new BufferedInputStream(is);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // Musik berulang terus
            clip.start();
            return clip;
        } catch (Exception e) {
            System.err.println("Error playing BGM: " + fileName);
            return null;
        }
    }
}