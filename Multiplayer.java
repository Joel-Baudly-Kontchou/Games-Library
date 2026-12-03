public class Multiplayer extends Game
{
    private int maxPlayers;

    public Multiplayer(String title, int AgeRating, double Rating, String platform, int maxPlayer)
    {
        super(title, AgeRating, Rating, platform);
        maxPlayers = 4;
    }

    public int getMaxPlayers()
    {
        return maxPlayers;
    }

    public void setMaxPlayers(int max)
    {
        maxPlayers = max;
    }

    public String toString()
    {
        return getTitle() + " (Multiplayer)";
    }

    public boolean equals(Object obj)
    {
        Multiplayer other = (Multiplayer) obj;
        return getTitle().equals(other.getTitle());
    }
}