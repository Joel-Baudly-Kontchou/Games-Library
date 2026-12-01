import java.util.ArrayList;

/**
 * Write a description of class GameSession here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameSession 
{
    // instance variables - replace the example below with your own
    private double startTime; 
    private double endTime; 
    private double duration; 
    private ArrayList<Game> game; 

    /**
     * Constructor for objects of class GameSession
     */
    public GameSession(double startTime, double endTime)
    {
       this.startTime = startTime; 
       this.endTime = endTime; 
       this.duration = endTime - startTime; 
    }
    
    public void startTime(){
        System.out.println("Game Started at:" + startTime);
    }
    
    public void endTime(){
        System.out.println("Game Ended at:" + endTime);
        System.out.println("Duration:" + duration); 
    }
    
    public double getStartTime() {
    return startTime;
    }

    public double getEndTime() {
    return endTime;
    }

    public double getDuration() {
    return duration;
    }

    public void setStartTime(double startTime) {
    this.startTime = startTime;
    }

    public void setEndTime(double endTime) {
    this.endTime = endTime;
    }

    public String toString() {
    return "Session from " + startTime + " to " + endTime + " (Duration: " + duration + ")";
    }

    public boolean equals(Object obj) {
    GameSession other = (GameSession) obj;
    return this.startTime == other.startTime && this.endTime == other.endTime;
    }
}