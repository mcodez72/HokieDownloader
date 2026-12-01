package hokiedownloader;

import java.net.URI;
import java.net.URISyntaxException;

// -------------------------------------------------------------------------
/**
 * MODEL. Turns a pasted URL into a clean file name or rejects it, thus it never
 * prints and only throws an exception with a message for the controller to
 * show.
 *
 * @author Mikey, shafiursarker
 * @version Dec 1, 2026
 */
public class UrlParser
{

    /**
     * The file types we allow, which are PDF, Word, PNG and text files, thus
     * any other type is rejected.
     */
    private static final String[] FILE_TYPES =
        { "pdf", "doc", "docx", "png", "txt" };

    /**
     * Gets the file name at the end of a URL.
     *
     * @param url
     *            the URL the user pasted
     * @return the file name
     * @throws IllegalArgumentException
     *             if the URL is empty, too long, not http or https, contains
     *             dangerous path patterns, has no file name, or is not a
     *             supported file type
     */
    public static String parseFileName(String url)
    {
        if (url == null || url.trim().isEmpty())
        {
            throw new IllegalArgumentException("URL cannot be empty");
        }

        url = url.trim();

        if (url.length() > 2048)
        {
            throw new IllegalArgumentException("URL is too long");
        }

        if (url.contains("\\"))
        {
            throw new IllegalArgumentException("Not a valid URL");
        }

        try
        {
            URI uri = new URI(url);

            String scheme = uri.getScheme();
            if (scheme == null || uri.getHost() == null
                || (!scheme.equalsIgnoreCase("http")
                    && !scheme.equalsIgnoreCase("https")))
            {
                throw new IllegalArgumentException("Not a valid URL");
            }

            String path = uri.getPath();

            if (path == null || path.isEmpty())
            {
                throw new IllegalArgumentException("No file name found in URL");
            }

            if (path.contains(".."))
            {
                throw new IllegalArgumentException("Not a valid URL");
            }

            String filename = path.substring(path.lastIndexOf("/") + 1);
            if (filename.isEmpty())
            {
                throw new IllegalArgumentException("No file name found in URL");
            }

            if (!isSupportedType(filename))
            {
                throw new IllegalArgumentException("Not a supported file type");
            }

            return filename;
        }
        catch (URISyntaxException e)
        {
            throw new IllegalArgumentException("Not a valid URL");
        }
    }


    /**
     * Checks if the file name ends in one of our allowed file types, and a file
     * with no type at all is not allowed.
     *
     * @param filename
     *            the file name from the URL
     * @return true if the file type is in the list
     */
    private static boolean isSupportedType(String filename)
    {
        int dot = filename.lastIndexOf(".");
        if (dot == -1)
        {
            return false;
        }
        String type = filename.substring(dot + 1).toLowerCase();
        for (String allowed : FILE_TYPES)
        {
            if (type.equals(allowed))
            {
                return true;
            }
        }
        return false;
    }
}
