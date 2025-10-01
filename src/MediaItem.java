public abstract class MediaItem
{
    private int ID;
    private String title;

    public MediaItem(int ID, String title)
    {
        this.ID = ID;
        this.title = title;
    }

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
