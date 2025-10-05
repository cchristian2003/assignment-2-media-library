public class Movie extends MediaItem
{
    private String director;
    private int year;
    private int runtimeMins;

    public Movie(int ID, String title, String director, int year, int runtimeMins)
    {
        super(ID, title);
        this.director = director;
        this.year = year;
        this.runtimeMins = runtimeMins;
    }

    @Override
    public void summary()
    {
        System.out.println("Movie " + getID() + ": " + getTitle() + " directed by "
        + director + " was released in " + year + " and has a runtime of "
        + runtimeMins + " minutes.");
    }

    public String getDirector()
    {
        return director;
    }

    public void setDirector(String director)
    {
        this.director = director;
    }

    public int getYear()
    {
        return year;
    }

    public void setYear(int year)
    {
        this.year = year;
    }

    public int getRuntimeMins()
    {
        return runtimeMins;
    }

    public void setRuntimeMins(int runtimeMins)
    {
        this.runtimeMins = runtimeMins;
    }

    @Override
    public String toString()
    {
        return ("Movie," + super.getID() + "," + super.getTitle() + ","
                + director + "," + year + "," + runtimeMins);
    }
}
