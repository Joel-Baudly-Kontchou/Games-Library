public class Online extends Game
{
    private boolean onlineSupport;

    public Online(String title, int AgeRating, double Rating, String platform)
    {
        super(title, AgeRating, Rating, platform);
        onlineSupport = true;
    }

    public void startGame()
    {
        System.out.println("Starting online game...");
    }
}