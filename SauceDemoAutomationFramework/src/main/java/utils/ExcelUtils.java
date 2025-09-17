package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    private static final String TESTDATA_PATH = "src/test/resources/testdata.xlsx";

    public static Object[][] getTestData(String sheetName) {
        try (FileInputStream fis = new FileInputStream(TESTDATA_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in " + TESTDATA_PATH);
            }

            int rows = sheet.getPhysicalNumberOfRows();
            if (rows <= 1) return new Object[0][0];

            int cols = sheet.getRow(0).getLastCellNum();
            Object[][] data = new Object[rows - 1][cols];
            DataFormatter formatter = new DataFormatter();

            for (int r = 1; r < rows; r++) {
                Row row = sheet.getRow(r);
                if (row == null) {
                    for (int c = 0; c < cols; c++) data[r - 1][c] = "";
                    continue;
                }

                for (int c = 0; c < cols; c++) {
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    data[r - 1][c] = formatter.formatCellValue(cell);
                }
            }
            return data;

        } catch (IOException e) {
            throw new RuntimeException("Failed reading test data from " + TESTDATA_PATH, e);
        }
    }
}
