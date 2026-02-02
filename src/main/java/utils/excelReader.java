package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class excelReader {
    Workbook workbook;

    public excelReader(String path) {
        try {
            FileInputStream fis = new FileInputStream(path);
            workbook = new XSSFWorkbook(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getData(String sheetName, int row, int col) {
        return workbook.getSheet(sheetName).getRow(row).getCell(col).toString();
    }
}
