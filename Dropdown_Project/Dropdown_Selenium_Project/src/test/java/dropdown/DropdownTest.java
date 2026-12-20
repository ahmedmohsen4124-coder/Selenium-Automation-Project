package dropdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Automated tests for the Dropdown page of "The Internet" (Herokuapp).
 * Page: https://the-internet.herokuapp.com/dropdown
 *
 * Equivalence Partitioning classes:
 *   EP01 - Valid option "Option 1"
 *   EP02 - Valid option "Option 2"
 *   EP03 - Default placeholder "Please select an option" (disabled / not selectable)
 * Boundary Value Analysis: Not Applicable (fixed list, no numeric limits).
 */
public class DropdownTest {

    private static final String URL = "https://the-internet.herokuapp.com/dropdown";

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(URL);
        // Explicit wait until the dropdown is present and visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown")));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private Select getDropdown() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("dropdown")));
        return new Select(element);
    }

    @Test
    @DisplayName("TC01 - Select Option 1")
    void tc01_selectOption1() {
        Select dropdown = getDropdown();

        dropdown.selectByVisibleText("Option 1");

        assertEquals("Option 1", dropdown.getFirstSelectedOption().getText(),
                "Option 1 should be the selected option");
        assertEquals("1", dropdown.getFirstSelectedOption().getAttribute("value"),
                "Selected option value should be 1");
    }

    @Test
    @DisplayName("TC02 - Select Option 2")
    void tc02_selectOption2() {
        Select dropdown = getDropdown();

        dropdown.selectByVisibleText("Option 2");

        assertEquals("Option 2", dropdown.getFirstSelectedOption().getText(),
                "Option 2 should be the selected option");
        assertEquals("2", dropdown.getFirstSelectedOption().getAttribute("value"),
                "Selected option value should be 2");
    }

    @Test
    @DisplayName("TC03 - Verify default state and available options")
    void tc03_verifyDefaultState() {
        Select dropdown = getDropdown();

        // Default selected option is the placeholder
        WebElement defaultOption = dropdown.getFirstSelectedOption();
        assertEquals("Please select an option", defaultOption.getText(),
                "Placeholder should be selected by default");

        // Placeholder is disabled, so it cannot be chosen by the user (negative check)
        assertFalse(defaultOption.isEnabled(), "Placeholder option should be disabled");

        // The list contains exactly 3 entries: placeholder, Option 1, Option 2
        List<WebElement> options = dropdown.getOptions();
        assertEquals(3, options.size(), "Dropdown should contain 3 options");
        assertEquals("Option 1", options.get(1).getText());
        assertEquals("Option 2", options.get(2).getText());
        assertTrue(options.get(1).isEnabled() && options.get(2).isEnabled(),
                "Option 1 and Option 2 should be enabled");
    }
}
