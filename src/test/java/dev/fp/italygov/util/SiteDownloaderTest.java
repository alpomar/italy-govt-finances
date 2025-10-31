package dev.fp.italygov.util;

import dev.fp.italygov.core.SiteDownloader;
import org.junit.jupiter.api.*;
import java.nio.file.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class SiteDownloaderTest {

    private SiteDownloader downloader;

    @BeforeEach
    void setUp() {
        downloader = new SiteDownloader();
    }

    @Test
    void testSaveToFile_writesContentToFile() throws IOException {
        String fileContent = "Hello World!";
        Path tempFile = Files.createTempFile("test-save.txt", null);

        boolean isFileSaved = downloader.saveToFile(fileContent, tempFile.toString());
        assertTrue(isFileSaved);

        String savedContent = Files.readString(tempFile);
        assertEquals(fileContent, savedContent);

        Files.deleteIfExists(tempFile);
    }

    @Test
    void testSaveToFile_handlesInvalidPath() {
        String content = "Hello World!";
        String invalidPath = "/invalid/path/test-save.txt";

        boolean result = downloader.saveToFile(content, invalidPath);

        assertFalse(result);
    }

    @Test
    void testDownload_callsSaveToFile() throws Exception {
        String content = "Hello World!";
        Path tempFile = Files.createTempFile("test-save", null);

        boolean result = downloader.download(content, tempFile.toString());
        assertTrue(result, "Download should return true");

        String savedContent = Files.readString(tempFile);
        assertEquals(content, savedContent);

        Files.deleteIfExists(tempFile);
    }

    @Test
    void testGetSourceCode_realHttpCall() throws Exception {
        String url = "https://duckduckgo.com/";

        String source = downloader.getSourceCode(url);

        assertNotNull(source);
        assertTrue(source.contains("html"), "Should contain HTML tag");
    }
}
