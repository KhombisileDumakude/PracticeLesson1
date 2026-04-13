package Utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;


public class ReadFromFile {

    private static String testData1 = System.getProperty("user.dir")+"/src/test/java/TestData/testData1.xlsx";

    public static DataFormatter dataformatter = new DataFormatter();

    static FileInputStream fs;

    static{
        try{
            fs = new FileInputStream(testData1);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    static XSSFWorkbook workbook;
    static{
        try{ workbook = new XSSFWorkbook(fs);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static XSSFSheet sheet = workbook.getSheet("login");

    public static String email = sheet.getRow(1).getCell(0).getStringCellValue();

    //public static String password = sheet.getRow(1).getCell(1).getStringCellValue();

    public static String password = dataformatter.formatCellValue(sheet.getRow(1).getCell(1));
}