import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
public class Main {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        LocalTime alarmtime=null;
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("HH:mm:ss");
        while (alarmtime==null) {
            try{
                System.out.println("enter the alarm time(HH:MM:SS)");
                String input_time=s.nextLine();
                alarmtime=LocalTime.parse(input_time, formatter);
                System.out.println("the time set : "+alarmtime);
                AlarmClock c=new AlarmClock(alarmtime);
                Thread alThread=new Thread(c);
                alThread.start();
        }
            catch(DateTimeParseException e){
                System.out.println("invalid time please enter a valid time format HH:MM:SS");
            }
        }
    }
    
}