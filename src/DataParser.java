import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

/**
 * Handles loading and saving media items from CSV and binary files.
 */
public class DataParser
{
    static ArrayList<MediaItem> media = new ArrayList<MediaItem>();
    private static String filename = "src/catalog.csv";
    private static String binFilename = "src/catalog.bin";

    /**
     * Loads media items from the CSV file.
     *
     * @return ArrayList of MediaItem objects read from the CSV
     */
    public static ArrayList<MediaItem> getMedia()
    {
        try(BufferedReader in = new BufferedReader(new FileReader(filename)))
        {
            String line = in.readLine();
            while(line != null)
            {
                String[] categories = line.split(",");
                String type = categories[0];
                String ID = categories[1];
                String title = categories[2];
                String contributor = categories[3];
                String year = categories[4];
                String duration = categories[5];

                int i = Integer.parseInt(ID);
                int y = Integer.parseInt(year);
                int d = Integer.parseInt(duration);

                switch(type)
                {
                    case "Book":
                        Book b = new Book(i, title, contributor, y, d);
                        media.add(b);
                        break;
                    case "Movie":
                        Movie m = new Movie(i, title, contributor, y, d);
                        media.add(m);
                        break;
                    case "Album":
                        Album a  = new Album(i, title, contributor, y, d);
                        media.add(a);
                        break;
                    default:
                        break;
                }

                line = in.readLine();
            }
        }

        catch (FileNotFoundException e)
        {
            System.out.println("File " + filename + " not found.");
            return null;
        }

        catch (IOException e)
        {
            System.out.println("Error reading file " + filename + ".");
        }

        return media;
    }

    /**
     * Saves the media catalog to a CSV file.
     */
    public static void saveMedia()
    {
        try(PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(filename))))
        {
            for (MediaItem m : media)
            {
                out.println(m.toString());
            }
            System.out.println("Media successfully saved to file!");
        }

        catch (IOException e)
        {
            System.out.println("Error writing file " + filename + ".");
        }
    }

    /**
     * Saves the media catalog to a binary file using Java serialization.
     */
    public static void saveMediaBinary()
    {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(binFilename)))
        {
            out.writeObject(media);
            System.out.println("Media saved to bin file!");
        }

        catch (IOException e)
        {
            System.out.println("Error writing to file.");
        }

    }
}
