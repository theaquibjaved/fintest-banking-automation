
package com.aquib.fintest.utils;

import com.aquib.fintest.testdata.UserData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ExcelReader {

    private ExcelReader() {
    }

    public static List<UserData> readExcel(String fileName, String sheetName) {

        List<UserData> users;
        try (InputStream inputStream = ExcelReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName);
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            DataFormatter formatter = new DataFormatter();

            users = StreamSupport.stream(sheet.spliterator(), false)
                    .skip(1)                    // header row
                    .filter(row -> row != null)
                    .map(row -> new UserData()
                            .setUsername(formatter.formatCellValue(row.getCell(0)))
                            .setPassword(formatter.formatCellValue(row.getCell(1)))
                            .setFirstName(formatter.formatCellValue(row.getCell(2)))
                            .setLastName(formatter.formatCellValue(row.getCell(3)))
                    )
                    .collect(Collectors.toList());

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
