package main;
import GUI.UI;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.net.URL;

public class Sound {
    public Clip musicClip;
    public Clip seClip;
    URL soundURL[] = new URL[10];

    public Sound(){

        soundURL[0] = getClass().getResource("/Sound/MusicLvl1.wav");
        soundURL[1] = getClass().getResource("/Sound/MusicLvl2.wav");
        soundURL[2] = getClass().getResource("/Sound/MusicLvl3.wav");
        soundURL[3] = getClass().getResource("/Sound/Attack.wav");
        soundURL[4] = getClass().getResource("/Sound/Dash.wav");
        soundURL[5] = getClass().getResource("/Sound/Monster1.wav");
        soundURL[6] = getClass().getResource("/Sound/Monster2.wav");
        soundURL[7] = getClass().getResource("/Sound/Monster3.wav");
        soundURL[8] = getClass().getResource("/Sound/Parry.wav");
        soundURL[9] = getClass().getResource("/Sound/Music_Boss.wav");
    }

    public void setMusic(int i) {
        try {
            if (musicClip != null && musicClip.isOpen()) {
                musicClip.stop();
                musicClip.close();
            }
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            musicClip = AudioSystem.getClip();
            musicClip.open(ais);
            setVolume(musicClip);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playMusic() {
        if (musicClip != null) {
            musicClip.start();
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void stopMusic() {
        if (musicClip != null && musicClip.isRunning()) {
            musicClip.stop();
            musicClip.setFramePosition(0);
        }
    }

    // ---------- SOUND EFFECT METHODS ----------
    public void playSE(int i) {
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            seClip = AudioSystem.getClip();
            seClip.open(ais);
            seClip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- VOLUME ----------
    public static void setVolume(Clip clip) {
        try {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float dB;
            if (UI.volume == 0) {
                dB = -80f;
            } else {
                dB = (float) (20f * Math.log10(UI.volume));
            }
            gainControl.setValue(dB);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}