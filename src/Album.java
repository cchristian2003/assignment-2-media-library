import java.io.Serializable;

/**
 * Represents an Album media item.
 */
public class Album extends MediaItem implements Serializable
{
    private String artist;
    private int year;
    private int trackCount;
    private static int albumIncrementID = 1;

    public Album(int ID, String title, String artist, int year, int trackCount)
    {
        super(assignID(ID), title);
        this.artist = artist;
        this.year = year;
        this.trackCount = trackCount;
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
            return albumIncrementID++;
        }
        else if (ID >= albumIncrementID)
        {
            albumIncrementID = ID + 1;
        }
        return ID;
    }

    @Override
    public void summary()
    {
        System.out.println("Album " + getID() + ": " + getTitle() + " was made by "
        + artist + ", it was released in " + year + " and has a track count of "
        + trackCount + " songs.");
    }

    public String getArtist()
    {
        return artist;
    }

    public void setArtist(String artist)
    {
        this.artist = artist;
    }

    public int getYear()
    {
        return year;
    }

    public void setYear(int year)
    {
        this.year = year;
    }

    public int getTrackCount()
    {
        return trackCount;
    }

    public void setTrackCount(int trackCount)
    {
        this.trackCount = trackCount;
    }

    @Override
    public String toString()
    {
        return ("Album," + super.getID() + "," + super.getTitle() + ","
                + artist + "," + year + "," + trackCount);
    }
}
