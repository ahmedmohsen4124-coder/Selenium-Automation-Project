package com.softwaretesting.upload;

import java.io.File;
import java.nio.file.Path;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;

class FileUploadTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String UPLOAD_URL =
            "https://the-internet.herokuapp.com/upload";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(UPLOAD_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("file-upload")));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void TC01_uploadValidTextFile() {
        uploadFile("valid-upload.txt");

        assertEquals("File Uploaded!",
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h3"))).getText());
        assertEquals("valid-upload.txt",
                driver.findElement(By.id("uploaded-files")).getText().trim());
    }

    @Test
    void TC02_uploadValidCsvFile() {
        uploadFile("valid-upload.csv");

        assertEquals("File Uploaded!",
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h3"))).getText());
        assertEquals("valid-upload.csv",
                driver.findElement(By.id("uploaded-files")).getText().trim());
    }

    @Test
    void TC03_submitWithoutSelectingFileDoesNotShowUploadSuccess() {

        driver.findElement(By.id("file-submit")).click();

        boolean successHeading = driver.findElements(By.tagName("h3")).stream()
                .anyMatch(element -> element.isDisplayed()
                        && element.getText().trim().equals("File Uploaded!"));


        boolean uploadedFileName = driver.findElements(By.id("uploaded-files")).stream()
                .anyMatch(element -> element.isDisplayed()
                        && !element.getText().trim().isEmpty());


        assertFalse(successHeading && uploadedFileName,
                "A successful upload confirmation must not appear when no file was selected.");
    }

    private void uploadFile(String resourceName) {
        File file = getResourceFile(resourceName);
        WebElement fileInput = driver.findElement(By.id("file-upload"));


        fileInput.sendKeys(file.getAbsolutePath());


        driver.findElement(By.id("file-submit")).click();
    }

    private File getResourceFile(String resourceName) {
        Path path = Path.of("src", "test", "resources", "test-files", resourceName)
                .toAbsolutePath().normalize();
        File file = path.toFile();

        assertTrue(file.exists(), "Test file was not found: " + path);
        return file;
    }
}
