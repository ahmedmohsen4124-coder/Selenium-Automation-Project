# File Upload - Test Design

## Preconditions
- The practice website is reachable.
- Google Chrome and Java 17 are installed.
- Test resources are present in `src/test/resources/test-files`.

## Test cases

### TC01 - Upload a valid TXT file
1. Open the File Upload page.
2. Set the file input to `valid-upload.txt`.
3. Click Upload.
4. Verify the success heading and exact uploaded filename.

Expected: `File Uploaded!` is displayed and `valid-upload.txt` appears.

### TC02 - Upload a valid CSV file
1. Open the File Upload page.
2. Set the file input to `valid-upload.csv`.
3. Click Upload.
4. Verify the success heading and exact uploaded filename.

Expected: `File Uploaded!` is displayed and `valid-upload.csv` appears.

### TC03 - Submit without selecting a file
1. Open the File Upload page.
2. Leave the file input empty.
3. Click Upload.
4. Verify that a successful upload confirmation is not displayed.

Expected: No successful uploaded-file confirmation is displayed.

## EP (Equivalence Partitioning)
- Selected file: representative valid test data includes TXT and CSV files.
- No file selected: invalid/incomplete input class.

Do not claim that a file extension is invalid unless the website's visible rules actually reject it.

## BVA (Boundary Value Analysis)
Not Applicable for this page's documented visible rules in this test scope. No meaningful minimum/maximum numeric boundary is stated for file size or filename length. Do not invent one.

## Actual result and status
Fill these fields only after running each test:
- Actual result:
- Status: Pass / Fail
- Screenshot/evidence:
