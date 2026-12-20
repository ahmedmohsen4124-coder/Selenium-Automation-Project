# The Internet - File Upload Automation

A Maven + Java + Selenium WebDriver + JUnit 5 automation project for the **File Upload** feature on:

https://the-internet.herokuapp.com/upload

## Tools
- Java 17
- Maven
- Selenium WebDriver 4
- JUnit 5
- Eclipse IDE
- Google Chrome

Selenium Manager (bundled with Selenium 4) is used to manage ChromeDriver. No manual ChromeDriver path is configured.

## Project structure
```text
TheInternet_FileUpload_Automation/
├── pom.xml
├── README.md
└── src/
    └── test/
        ├── java/com/softwaretesting/upload/FileUploadTest.java
        └── resources/test-files/
            ├── valid-upload.txt
            └── valid-upload.csv
```

## How to run
1. Install JDK 17, Maven, and Google Chrome.
2. Extract the project ZIP.
3. In Eclipse: **File > Import > Existing Maven Projects**, then select the extracted project folder.
4. Right-click the project > **Maven > Update Project**.
5. Run `FileUploadTest.java` as **JUnit Test**, or open a terminal in the project folder and run:
   ```bash
   mvn clean test
   ```

The first run needs an internet connection to download Maven dependencies and access the practice website.

## Automated test cases

| ID | Scenario | Type | Test data | Expected result |
|---|---|---|---|---|
| TC01 | Upload a valid TXT file | Positive | `valid-upload.txt` | Success heading appears and uploaded filename matches |
| TC02 | Upload a valid CSV file | Positive | `valid-upload.csv` | Success heading appears and uploaded filename matches |
| TC03 | Submit without selecting a file | Negative | No file selected | A successful upload confirmation must not appear |

## EP analysis
The page exposes a file-selection input and an Upload action. The test design uses these representative classes:

| Input/feature | Equivalence class | Representative test data |
|---|---|---|
| File selection | File selected | TXT file (`valid-upload.txt`) |
| File selection | File selected | CSV file (`valid-upload.csv`) |
| File selection | No file selected | Leave the input empty |

**Important:** The project does not assume that the website rejects particular extensions. The two selected file types are representative successful uploads, not evidence of an extension allow-list.

## BVA analysis
**Not Applicable (N/A)** for the current test scope. The visible page does not publish a minimum/maximum file size, filename length, or other numeric boundary. Per the project instructions, do not invent limits. If the instructor or website later provides a documented limit, add values just below, at, and just above that limit.

## Selenium implementation notes
- `By.id("file-upload")` locates the file input.
- `sendKeys(absolutePath)` supplies the local file path. Selenium does not automate the operating-system file chooser dialog.
- `By.id("file-submit")` locates the Upload button.
- `WebDriverWait` waits for the upload input and success heading.
- JUnit assertions verify the visible result and uploaded filename.
- `@BeforeEach` creates a fresh browser for every test; `@AfterEach` closes it with `quit()`.
- No `Thread.sleep()` is used.

## Execution evidence
Run the suite on your own machine and add the real results and JUnit screenshots to the team report. Do not claim tests passed until you have executed them locally.

## Git workflow
Create your own feature branch, for example:
```bash
git checkout -b feature/member-name-file-upload
```
Commit and push your work, then open a Pull Request into the team's `main` branch. Do not push directly to `main`.

## Limitations
- Tests require an internet connection and a working Chrome installation.
- The negative test verifies absence of the success confirmation; the exact error response may depend on the website/server.
- This project covers only the File Upload feature, not the entire team website.
