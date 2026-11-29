public class SinglePlayer extends Game
{
    public SinglePlayer(String title, int AgeRating, double Rating, String platform)
    {
        super(title, AgeRating, Rating, platform);
    }

    public void startGame()
    {
        System.out.println("Starting single player game...");
    }
}