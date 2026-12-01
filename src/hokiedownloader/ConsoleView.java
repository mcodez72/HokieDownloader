package hokiedownloader;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

// -------------------------------------------------------------------------
/**
 * VIEW. Handles all console output and raw user input for Hokie Downloader
 * without executing any business logic or modifying model state.
 *
 * @author Mikey, shafiursarker
 * @version Dec 1, 2026
 */
public class ConsoleView
{

    private Scanner scanner = new Scanner(System.in);

    /**
     * Displays the main menu options to the console.
     */
    public void displayMenu()
    {
        System.out.println("\n--- Hokie Downloader ---");
        System.out.println("1. Download a file");
        System.out.println("2. Display download queue");
        System.out.println("3. Download a file (URGENT)");
        System.out.println("4. Start downloads");
        System.out.println("5. Exit");
        System.out.print("Choice: ");
    }


    /**
     * Reads a single line of raw input from the user.
     *
     * @return the line typed by the user, or null if input ends
     */
    public String readLine()
    {
        try
        {
            return scanner.nextLine();
        }
        catch (NoSuchElementException e)
        {
            return null;
        }
    }


    /**
     * Prints a formatted status or error message to the console.
     *
     * @param message
     *            the text to display
     */
    public void showMessage(String message)
    {
        System.out.println(message);
    }


    /**
     * Checks if the user pressed Enter without waiting for them, thus the
     * downloads keep counting down while it checks.
     *
     * @return true if the user typed something
     */
    public boolean hasInput()
    {
        try
        {
            return System.in.available() > 0;
        }
        catch (IOException e)
        {
            return false;
        }
    }


    /**
     * Prints the completed files, the file downloading now, and the files still
     * waiting.
     *
     * @param current
     *            the file downloading now, or null
     * @param queued
     *            every file in the queue from front to back
     * @param completed
     *            the finished files
     */
    public void showQueue(
        DownloadItem current,
        List<DownloadItem> queued,
        List<DownloadItem> completed)
    {
        System.out.println("------------------------------");
        for (DownloadItem item : completed)
        {
            System.out.println(item.getFileName() + " - Complete");
        }
        for (DownloadItem item : queued)
        {
            if (item == current)
            {
                System.out.println(
                    "Downloading: " + item.getFileName() + " - "
                        + item.getTimer() + "s remaining");
            }
            else
            {
                System.out.println("Waiting: " + item.getFileName());
            }
        }
    }
}
