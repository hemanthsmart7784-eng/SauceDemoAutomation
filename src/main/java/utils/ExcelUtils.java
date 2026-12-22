
package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

public class ExcelUtils {

    private static final String FILE_PATH =
            "E:\\LoginTestData.xlsx";

    // Common method to read Excel data
    private static Object[][] readExcelData(
            String sheetName, int columnCount) throws IOException {

        File excelFile = new File(FILE_PATH);

        System.out.println("Checking Excel file...");
        System.out.println("Path: " + excelFile.getAbsolutePath());
        System.out.println("Exists: " + excelFile.exists());
        System.out.println("Can Read: " + excelFile.canRead());

        try (FileInputStream file = new FileInputStream(excelFile);
             Workbook workbook = WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalStateException(
                        sheetName + " sheet not found in Excel file"
                );
            }

            int rowCount = sheet.getLastRowNum();

            Object[][] data = new Object[rowCount][columnCount];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= rowCount; i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    throw new IllegalStateException(
                            "Missing Excel row: " + (i + 1)
                    );
                }

                for (int j = 0; j < columnCount; j++) {

                    Cell cell = row.getCell(
                            j,
                            Row.MissingCellPolicy.RETURN_BLANK_AS_NULL
                    );

                    data[i - 1][j] = cell == null
                            ? ""
                            : formatter.formatCellValue(cell);
                }
            }

            return data;
        }
    }

    // Login DataProvider
    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() throws IOException {

        return readExcelData("LoginData", 4);
    }

    // Product DataProvider
    @DataProvider(name = "productData")
    public static Object[][] getProductData() throws IOException {

        return readExcelData("ProductData", 4);
    }
}
