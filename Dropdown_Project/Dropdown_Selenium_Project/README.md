# The Internet - Dropdown Page Tests (Selenium + JUnit 5)

## Website
https://the-internet.herokuapp.com/dropdown (The Internet - practice site)

## Assigned feature
Dropdown page. Test class: `src/test/java/dropdown/DropdownTest.java`
Suggested Git branch: `feature/<member-name>-dropdown`

## Test cases
| ID   | Scenario                                   | Type     |
|------|--------------------------------------------|----------|
| TC01 | Select "Option 1"                          | Positive |
| TC02 | Select "Option 2"                          | Positive |
| TC03 | Verify default state and available options | Negative / state check |

EP/BVA: see `DROPDOWN_TEST.pdf`. BVA is Not Applicable (fixed list of options, no numeric limits).

## Setup
- JDK 17+ (tested design for 17/21)
- Maven 3.9+
- Google Chrome (Selenium 4 Selenium Manager downloads the matching driver automatically; internet required)
- Eclipse: File > Import > Existing Maven Projects, then right-click project > Maven > Update Project

## Run
```
mvn test
```
or in Eclipse: right-click `DropdownTest.java` > Run As > JUnit Test.
