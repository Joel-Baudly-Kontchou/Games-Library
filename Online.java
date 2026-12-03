public class Online extends Game
{
    private String serverRegion;

    public Online(String title, int AgeRating, double Rating, String platform)
    {
        super(title, AgeRating, Rating, platform);
        serverRegion = "Global";
    }

    public String getServerRegion()
    {
        return serverRegion;
    }

    public void setServerRegion(String region)
    {
        serverRegion = region;
    }

    public String toString()
    {
        return getTitle() + " (Online) - " + serverRegion;
    }

    public boolean equals(Object obj)
    {
        Online other = (Online) obj;
        return getTitle().equals(other.getTitle());
    }
}