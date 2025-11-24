public class Album extends MediaItem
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
