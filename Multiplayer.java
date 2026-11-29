public class Multiplayer extends Game
{
    private int maxPlayers;

    public Multiplayer(String title, int AgeRating, double Rating, String platform, int maxPlayers)
    {
        super(title, AgeRating, Rating, platform);
        this.maxPlayers = maxPlayers;
    }

    public void startGame()
    {
        System.out.println("Starting multiplayer game...");
    }

    public int getMaxPlayers()
    {
        return maxPlayers;
    }
}