public class Book extends MediaItem
{
    private String author;
    private int year;
    private int pageCount;
    private static int bookIncrementID = 1;

    public Book(int ID, String title, String author, int year, int pageCount)
    {
        super(assignID(ID), title);
        this.author = author;
        this.year = year;
        this.pageCount = pageCount;
    }

    private static int assignID(int ID)
    {
        if (ID == 0)
        {
            return bookIncrementID++;
        }
        else if (ID >= bookIncrementID)
        {
            bookIncrementID = ID + 1;
        }
        return ID;
    }

    @Override
    public void summary()
    {
        System.out.println("Book " + getID() +  ": " +  getTitle() + " by "
        + author + ", was released in " + year + " and has a page count of "
        + pageCount);
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public int getYear()
    {
        return year;
    }

    public void setYear(int year)
    {
        this.year = year;
    }

    public int getPageCount()
    {
        return pageCount;
    }

    public void setPageCount(int pageCount)
    {
        this.pageCount = pageCount;
    }

    @Override
    public String toString()
    {
        return ("Book," + super.getID() + "," + super.getTitle() + ","
                + author + "," + year + "," + pageCount);
    }

}
