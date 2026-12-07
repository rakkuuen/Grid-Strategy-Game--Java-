import java.io.File;
import java.io.IOException;

import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;


public class PlayMusic {
    public PlayMusic(File filepath){
        System.out.println("music is playing?");
        Clip clip;
        try{
            AudioInputStream call911 = AudioSystem.getAudioInputStream(filepath);  
            clip = AudioSystem.getClip();
            clip.open(call911);
            clip.start();
          
        }
        catch(IOException e){
            System.out.println("Music file not found");
        }
        catch(Exception e){
          System.out.println("Music Playback Error");
        }
      }
    
}
