import java.util.ArrayList;
import java.util.Scanner;

/**
 * Write a description of class GameLibrary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GamesLibrary
{
    // instance variables - replace the example below with your own
    private ArrayList<Game> games; 

    /**
     * Constructor for objects of class GameLibrary
     */
    public GamesLibrary()
    {
        games = new ArrayList<>(); 
    }
    
    public void menu()
    {
    Scanner sc = new Scanner(System.in);
    int choice = 1;

    while(choice != 0){
        System.out.println("1. List games");
        System.out.println("2. Add game");
        System.out.println("3. Rate game");
        System.out.println("4. Top rated");
        System.out.println("5. Remove game");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        if(choice == 1){
            listGames();
        }
        else if(choice == 2){
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Platform: ");
            String platform = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            System.out.print("Rating: ");
            double rating = sc.nextDouble();
            sc.nextLine();
            System.out.print("Mode: ");
            String mode = sc.nextLine();

            GameMode g = new GameMode(title, age, rating, platform, mode);
            addGame(g);
            System.out.println("Added!");
        }
        else if(choice == 3){
            System.out.print("Title: ");
            String t = sc.nextLine();
            System.out.print("New rating: ");
            double r = sc.nextDouble();
            rateGame(t, r);
        }
        else if(choice == 4){
            topRated();
        }
        else if(choice == 5){
            System.out.print("Title: ");
            String t = sc.nextLine();
            removeGame(t);
        }
    }
    System.out.println("Bye");
    }
    
    public void listGames(){
        for(Game g : games){
            g.getDetails();
        }
    }
    
    public void topRated(){
       Game best = games.get(0);
       for(Game g : games){
        if(g.Rating > best.Rating){
            best = g;
        }
       }
       best.getDetails();
    }
    
    public void addGame(Game g){
            games.add(g);
    }
    
    public void rateGame(String title, double newRating){
        for(Game g : games){
            if(g.getTitle().equals(title)){
                g.Rating = newRating; 
                
                break;
            }
        }
    }
    
    public void removeGame(String title){
        for(int i=0; i<games.size(); i++){
            if(games.get(i).getTitle().equals(title)){
                games.remove(i);
                break; 
            }
        }
        
    }
}