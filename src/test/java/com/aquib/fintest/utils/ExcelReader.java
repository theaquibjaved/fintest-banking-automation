
package com.aquib.fintest.utils;

import com.aquib.fintest.testdata.UserData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    private ExcelReader() {
    }

    public static List<UserData> readExcel(String fileName, String sheetName) {

        List<UserData> users = new ArrayList<>();

        try (InputStream inputStream = ExcelReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName);
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                UserData user = new UserData()
                        .setUsername(formatter.formatCellValue(row.getCell(0)))
                        .setPassword(formatter.formatCellValue(row.getCell(1)))
                        .setFirstName(formatter.formatCellValue(row.getCell(2)))
                        .setLastName(formatter.formatCellValue(row.getCell(3)));

                users.add(user);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel file: " + fileName, e);
        }

        return users;
    }

    public static UserData getUserByUsername(String fileName, String sheetName, String username) {

        List<UserData> users = readExcel(fileName, sheetName);

        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + username)
                );
    }
}
