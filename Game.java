

/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game
{
    // instance variables - replace the example below with your own
    protected String title;
    protected int AgeRating; 
    protected double Rating;
    protected String platform; 
    protected int maxPlayers;

    /**
     * Constructor for objects of class Game
     */
    public Game(String title, int AgeRating, double Rating, String platform)
    {
          this.title = title; 
          this.AgeRating = AgeRating; 
          this.Rating = Rating; 
          this.platform = platform;
    }
    
    public int getMaxPlayers(){
        return maxPlayers;
    }
    
    public String getTitle(){
        return title; 
    }
    
    public double getRating(){
        return Rating;
    }
    
    public String getPlatform(){
        return platform;
    }
    
    public int getAgeRating(){
        return AgeRating;
    }
    
    public void setRating(double newRating){
        Rating = newRating; 
    }
    
    public void getDetails()
    {
        System.out.println("Title:" + title); 
        System.out.println("AgeRating:" + AgeRating);
        System.out.println("Rating:" + Rating); 
        System.out.println("Platform:" + platform);
    }
}