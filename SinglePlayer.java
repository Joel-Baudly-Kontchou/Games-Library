public class SinglePlayer extends Game
{
    private int estimatedHours;

    public SinglePlayer(String title, int AgeRating, double Rating, String platform)
    {
        super(title, AgeRating, Rating, platform);
        estimatedHours = 10;
    }

    public int getEstimatedHours()
    {
        return estimatedHours;
    }

    public void setEstimatedHours(int hours)
    {
        estimatedHours = hours;
    }

    public String toString()
    {
        return getTitle() + " (Single Player)";
    }

    public boolean equals(Object obj)
    {
        SinglePlayer other = (SinglePlayer) obj;
        return getTitle().equals(other.getTitle());
    }
}