import java.io.File;
import java.time.LocalTime;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
public class AlarmClock implements Runnable {
    private final LocalTime Alarmtime;
    AlarmClock(LocalTime Alarmtime){
        this.Alarmtime=Alarmtime;
    }
    @Override
    public void run(){
        while(LocalTime.now().isBefore(Alarmtime)){
            try{
                Thread.sleep(1000);
                System.out.printf("\r %02d:%02d:%02d", LocalTime.now().getHour(), LocalTime.now().getMinute(), LocalTime.now().getSecond());
            }
            catch(InterruptedException e){
                System.out.println("thread was interrupted");
            }
        }
        try{
            String filepath="c:\\Users\\sasmi\\Desktop\\alarm clock\\My Hero Academia Best Part of You Say Run.wav";
            File file= new File(filepath);
            AudioInputStream audiostream=AudioSystem.getAudioInputStream(file);
            Clip clip=AudioSystem.getClip();
            clip.open(audiostream);
            clip.start();
            Thread.sleep(30000);
            
        }
        catch(Exception e){
            System.out.println("cant play the song "+ e);
        }
        finally{
            System.out.println("have a great time!");
        }
    }
}
