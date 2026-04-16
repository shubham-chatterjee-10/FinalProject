package org.example.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelUtils {

    private final String excelPath;
    private Workbook workbook;
    private Sheet sheet;
    private FileInputStream fis;

    public ExcelUtils(String excelPath) throws IOException {
        this.excelPath = excelPath;
        fis = new FileInputStream(excelPath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheetAt(0);
    }

    public String getExpectedString(int rowIndex) {
        Row r = sheet.getRow(rowIndex);
        return r != null ? r.getCell(1).getStringCellValue() : "";
    }

    public int getExpectedInt(int rowIndex) {
        Row r = sheet.getRow(rowIndex);
        return r != null ? (int) r.getCell(1).getNumericCellValue() : 0;
    }

    public void writeResultString(int rowIndex, String actualValue, String expectedValue) {
        Row r = getOrCreateRow(rowIndex);
        getOrCreateCell(r, 2).setCellValue(actualValue);
        getOrCreateCell(r, 3).setCellValue(actualValue.equals(expectedValue) ? "Pass" : "Fail");
    }

    public void writeResultInt(int rowIndex, int actualValue, int expectedValue) {
        Row r = getOrCreateRow(rowIndex);
        getOrCreateCell(r, 2).setCellValue(actualValue);
        getOrCreateCell(r, 3).setCellValue(actualValue == expectedValue ? "Pass" : "Fail");
    }

    public void save() throws IOException {
        fis.close();
        FileOutputStream fos = new FileOutputStream(excelPath);
        workbook.write(fos);
        fos.close();
        workbook.close();
        System.out.println("Excel saved successfully.");
    }

    private Row getOrCreateRow(int rowIndex) {
        Row r = sheet.getRow(rowIndex);
        return r != null ? r : sheet.createRow(rowIndex);
    }

    private Cell getOrCreateCell(Row row, int colIndex) {
        Cell c = row.getCell(colIndex);
        return c != null ? c : row.createCell(colIndex);
    }
}