import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main application class for the Media Library.
 * Provides a CLI for listing, adding, and saving media items.
 */
public class MediaLibraryApp
{
    /**
     * Displays the menu options.
     */
    public static void displayMenu()
    {
        System.out.println("1.) List all media");
        System.out.println("2.) Add new media (Book/Movie/Album)");
        System.out.println("3.) Save catalog to CSV");
        System.out.println("4.) Save catalog to BIN");
        System.out.println("0.) Exit\n");
    }

    public static void main(String[] args)
    {
        System.out.println("Welcome to Media Library 1.0!");
        ArrayList<MediaItem> media = DataParser.getMedia();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch(choice)
                {
                case 1:

                    for(MediaItem m : media)
                        {
                            m.summary();
                            System.out.println("\n");
                        }
                    break;
                case 2:
                    System.out.println("Which media type would you like to archive? (Book/Movie/Album): ");
                    String mediaType = scanner.nextLine();

                    switch(mediaType.toLowerCase())
                    {
                        case "book":
                            System.out.print("Enter title: ");
                            String bTitle = scanner.nextLine();
                            System.out.print("Enter author: ");
                            String bAuthor = scanner.nextLine();
                            System.out.print("Enter year released: ");
                            int bYear = scanner.nextInt();
                            System.out.print("Enter page count: ");
                            int bPages = scanner.nextInt();
                            scanner.nextLine();

                            Book b = new Book(0, bTitle, bAuthor, bYear, bPages);
                            media.add(b);
                            System.out.println("Successfully added Book " + b.getID() + " " + b.getTitle() + " to the library!");
                            break;
                        case "movie":
                            System.out.print("Enter title: ");
                            String mTitle =  scanner.nextLine();
                            System.out.print("Enter director: ");
                            String mDirector = scanner.nextLine();
                            System.out.println("Enter year released: ");
                            int mYear = scanner.nextInt();
                            System.out.println("Enter runtime (in minutes): ");
                            int mRuntime = scanner.nextInt();
                            scanner.nextLine();

                            Movie m = new Movie(0, mTitle, mDirector, mYear, mRuntime);
                            media.add(m);
                            System.out.println("Successfully added Movie " + m.getID() + " " + m.getTitle() + " to the library!");
                            break;
                        case "album":
                            System.out.print("Enter title: ");
                            String aTitle = scanner.nextLine();
                            System.out.print("Enter artist: ");
                            String aArtist = scanner.nextLine();
                            System.out.print("Enter year released: ");
                            int aYear = scanner.nextInt();
                            System.out.println("Enter track count: ");
                            int aTrack = scanner.nextInt();
                            scanner.nextLine();

                            Album a =  new Album(0, aTitle, aArtist, aYear, aTrack);
                            media.add(a);
                            System.out.println("Successfully added Album " + a.getID() + " " + a.getTitle() + " to the library!");
                            break;
                        default:
                            System.out.println("Invalid choice. Please enter a valid media type (Book/Movie/Album): ");
                            break;
                    }
                    break;
                case 3:
                    DataParser.saveMedia();
                    break;
                case 4:
                    DataParser.saveMediaBinary();
                    break;
                default:
                    System.out.println("Invalid choice, please try again.\n");
                    break;
                }
        }   while(choice != 0);
        System.out.println("Goodbye!");
    }
}