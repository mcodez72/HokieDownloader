package hokiedownloader;

import student.TestCase;

// -------------------------------------------------------------------------
/**
 * Test class for UrlParser. Covers normal cases, URL cleaning, and all
 * bad-input and adversarial validation rules.
 *
 * @author Mikey
 * @version Dec 1, 2026
 */
public class UrlParserTest
    extends TestCase
{

    /**
     * Covers the default constructor for full test coverage.
     */
    public void testInstantiation()
    {
        UrlParser parser = new UrlParser();
        assertNotNull(parser);
    }


    /**
     * Tests normal parsing cases, including query dropping and space decoding.
     */
    public void testValidUrls()
    {
        assertEquals(
            "report.pdf",
            UrlParser.parseFileName("https://example.com/files/report.pdf"));

        assertEquals(
            "report.pdf",
            UrlParser.parseFileName(
                "https://example.com/files/report.pdf?token=abc#top"));

        assertEquals(
            "my report.pdf",
            UrlParser
                .parseFileName("https://example.com/files/my%20report.pdf"));

        assertEquals(
            "a.txt",
            UrlParser.parseFileName("  https://example.com/a.txt  "));
    }


    /**
     * Tests that null, empty, and blank URLs throw the correct exception.
     */
    public void testEmptyAndNullUrls()
    {
        try
        {
            UrlParser.parseFileName(null);
            fail("Should have thrown IllegalArgumentException");
        }
        catch (IllegalArgumentException e)
        {
            assertEquals("URL cannot be empty", e.getMessage());
        }

        try
        {
            UrlParser.parseFileName("");
            fail("Should have thrown IllegalArgumentException");
        }
        catch (IllegalArgumentException e)
        {
            assertEquals("URL cannot be empty", e.getMessage());
        }

        try
        {
            UrlParser.parseFileName("   ");
            fail("Should have thrown IllegalArgumentException");
        }
        catch (IllegalArgumentException e)
        {
            assertEquals("URL cannot be empty", e.getMessage());
        }
    }


    /**
     * Tests that URLs exceeding the 2048 character limit are rejected.
     */
    public void testUrlTooLong()
    {
        StringBuilder longUrl = new StringBuilder("https://example.com/");
        for (int i = 0; i < 2030; i++)
        {
            longUrl.append("a");
        }

        try
        {
            UrlParser.parseFileName(longUrl.toString());
            fail("Should have thrown IllegalArgumentException for length");
        }
        catch (IllegalArgumentException e)
        {
            assertEquals("URL is too long", e.getMessage());
        }
    }


    /**
     * Tests URLs that end in a slash or lack a valid file name.
     */
    public void testNoFileName()
    {
        try
        {
            UrlParser.parseFileName("https://vt.edu/");
            fail("Should have thrown IllegalArgumentException");
        }
        catch (IllegalArgumentException e)
        {
            assertEquals("No file name found in URL", e.getMessage());
        }
    }


    /**
     * Tests adversarial inputs and invalid URL syntax.
     */
    public void testInvalidUrlSyntax()
    {
        String[] badUrls = {
            "hello",
            "javascript:alert(1)",
            "https://vt.edu/../secret.txt",
            "https://vt.edu/%2e%2e/secret.txt",
            "https://vt.edu/files\\report.pdf"
        };

        for (String bad : badUrls)
        {
            try
            {
                UrlParser.parseFileName(bad);
                fail("Should have rejected: " + bad);
            }
            catch (IllegalArgumentException e)
            {
                assertEquals("Not a valid URL", e.getMessage());
            }
        }
    }
}