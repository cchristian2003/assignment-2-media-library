import java.io.Serializable;

/**
 * Represents a Movie media item.
 */
public class Movie extends MediaItem implements Serializable
{
    private String director;
    private int year;
    private int runtimeMins;
    private static int movieIncrementID = 1;

    public Movie(int ID, String title, String director, int year, int runtimeMins)
    {
        super(assignID(ID), title);
        this.director = director;
        this.year = year;
        this.runtimeMins = runtimeMins;
    }

    /**
     * Assigns a unique ID for the item.
     * If the ID passed in is 0, it means this is new being added via CLI,
     * so it returns the next available ID and increments the static counter.
     * If the ID passed in is greater than or equal to the current counter,
     * it updates the counter to be one higher than the given ID (used when loading from CSV).
     *
     * @param ID the ID from CSV or 0 for a new item
     * @return the assigned unique ID
     */
    private static int assignID(int ID)
    {
        if (ID == 0)
        {
            return movieIncrementID++;
        }
        else if (ID >= movieIncrementID)
        {
            movieIncrementID = ID + 1;
        }
        return ID;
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
