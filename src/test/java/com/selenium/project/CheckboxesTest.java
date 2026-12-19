
package com.selenium.project;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CheckboxesTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Test Case 1: Select Checkbox 1
    @Test
    public void selectCheckbox1Test() throws InterruptedException {

        List<WebElement> checkboxes = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#checkboxes input[type='checkbox']")
            )
        );

        WebElement checkbox1 = checkboxes.get(0);

        checkbox1.click();

        assertTrue(checkbox1.isSelected(),
            "Checkbox 1 should be selected");

       
    }

    // Test Case 2: Unselect Checkbox 2
    @Test
    public void unselectCheckbox2Test() {

        List<WebElement> checkboxes = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#checkboxes input[type='checkbox']")
            )
        );

        WebElement checkbox2 = checkboxes.get(1);

        checkbox2.click();

        assertFalse(checkbox2.isSelected(),
            "Checkbox 2 should be unselected");
    }

    // Test Case 3: Verify Initial States
    @Test
    public void verifyInitialStatesTest() {

        List<WebElement> checkboxes = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#checkboxes input[type='checkbox']")
            )
        );

        assertFalse(checkboxes.get(0).isSelected(),
            "Checkbox 1 should be unselected initially");

        assertTrue(checkboxes.get(1).isSelected(),
            "Checkbox 2 should be selected initially");
    }

    // Close browser after each test
    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
