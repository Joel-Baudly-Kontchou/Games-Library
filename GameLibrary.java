import java.util.ArrayList;
import java.util.Scanner;
/**
 * Write a description of class GameLibrary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class GameLibrary
{
    private ArrayList<Game> games;
    private int maxPlayers;

    public GameLibrary()
    {
        games.add(new SinglePlayer("Zelda", 10, 9.5, "Switch"));
        games.add(new Multiplayer("Fifa 25", 3, 8.5, "PS5", 4));
        games.add(new Online("Fortnite", 12, 8.0, "PC"));
        games.add(new SinglePlayer("Mario Odyssey", 7, 9.0, "Switch"));
    }
    
     public void addGame(Game g)
    {
        games.add(g);
    }

    public void listGames()
    {
        for(Game g : games){
            g.getDetails();
            System.out.println("---------------");
        }
    }

    public void rateGame(String title, double newRating)
    {
        for(Game g : games){
            if(g.getTitle().equals(title)){
                g.setRating(newRating);
                break;
            }
            else if (newRating < 0 || newRating > 10) {
                System.out.println("Rating must be between 0 and 10");
                return;
            }
        }
    }

    public void topRated()
    {
        if(games.isEmpty()){
            System.out.println("No games");
            return;
        }

        Game best = games.get(0);
        for(Game g : games){
            if(g.getRating() > best.getRating()){
                best = g;
            }
        }
        best.getDetails();
    }

    public void removeGame(String title)
    {
        for(int i = 0; i < games.size(); i++){
            if(games.get(i).getTitle().equals(title)){
                games.remove(i);
                break;
            }
        }
    }

    public ArrayList<Game> getGames()
    {
        return games;
    }

    public void setGames(ArrayList<Game> games)
    {
        this.games = games;
    }

    public String toString()
    {
        return "Library has " + games.size() + " games";
    }

    public boolean equals(Object obj)
    {
        GameLibrary other = (GameLibrary) obj;
        return games.size() == other.games.size();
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
                System.out.print("Age Rating: ");
                int AgeRating = sc.nextInt();
                System.out.print("Rating: ");
                double Rating = sc.nextDouble();
                sc.nextLine();

                System.out.println("Choose type:");
                System.out.println("1. SinglePlayer");
                System.out.println("2. Multiplayer");
                System.out.println("3. Online");
                int type = sc.nextInt();
                sc.nextLine();

                Game g = null;
                if(type == 1){
                    g = new SinglePlayer(title, AgeRating, Rating, platform);
                }
                else if(type == 2){
                    g = new Multiplayer(title, AgeRating, Rating, platform, maxPlayers);
                }
                else if(type == 3){
                    g = new Online(title, AgeRating , Rating, platform);
                }

                if(g != null){
                    addGame(g);
                    System.out.println("Game added!");
                }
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
}