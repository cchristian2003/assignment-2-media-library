import java.io.Serializable;

/**
 * Abstract superclass representing a media item.
 * Can be a Book, Movie, or Album.
 */
public abstract class MediaItem implements Serializable
{
    private int ID;
    private String title;

    /**
     * Constructs a MediaItem with a given ID and title.
     *
     * @param ID the unique ID of the media item
     * @param title the title of the media item
     */
    public MediaItem(int ID, String title)
    {
        this.ID = ID;
        this.title = title;
    }

    /**
     * Prints a summary of the media item.
     * Must be overridden by subclasses.
     */
    public void summary(){};

    public int getID()
    {
        return ID;
    }

    public void setID(int ID)
    {
        this.ID = ID;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }
}
