package com.Skillsignal.automation.util;
import com.Skillsignal.automation.config.Config;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class ExcelUtil {
    public static List<String> readExcel(String sheetName, String tcId) {
        Config appConfig = new Config();
        List<String> data = new ArrayList<>();
        System.out.println(data.get(0));
            try {
            FileInputStream fis = new FileInputStream(appConfig.getTestDataPath());
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);
            int lastRowNum = sheet.getLastRowNum();
            for (int i=1; i<=lastRowNum; i++) {
                XSSFRow row = sheet.getRow(i);
                String tc = row.getCell(0).getStringCellValue();
                if (tc.equals(tcId)) {
                    for (int j=1; j<row.getLastCellNum()-1; j++) {
                        String cellValue = row.getCell(j).getStringCellValue();
                        cellValue = String.valueOf(row.getCell(j).getNumericCellValue());
                        data.add(cellValue);
                    }
                }
            }
            workbook.close();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}
