import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class DataParser
{
    static ArrayList<MediaItem> media = new ArrayList<MediaItem>();
    private static String filename = "src/catalog.csv";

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

    public static void saveMedia()
    {
        try(PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(filename))))
        {
            for (MediaItem m : media)
            {
                out.println(m.toString());
            }
        }

        catch (IOException e)
        {
            System.out.println("Error writing file " + filename + ".");
        }
    }
}
