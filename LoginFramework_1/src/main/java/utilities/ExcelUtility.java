package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    public static String getData(int row, int column) throws IOException
    {
        FileInputStream file = new FileInputStream("TestData/LoginData.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(file);

        XSSFSheet sheet =workbook.getSheet("Sheet1");

        String value = sheet.getRow(row) .getCell(column).getStringCellValue();

        workbook.close();

        return value;
    }
}