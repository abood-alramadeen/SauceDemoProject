package com.saucedemo.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtil {

    private String filePath;
    private Workbook workbook;
    private Sheet sheet;

    public ExcelUtil(String filePath, String sheetName) {
        this.filePath = filePath;
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Get total number of rows
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    // Get total number of columns
    public int getColumnCount() {
        return sheet.getRow(0).getPhysicalNumberOfCells();
    }

    // Get cell data as String
    public String getCellData(int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);
            return getCellValueAsString(cell);
        } catch (Exception e) {
            return "";
        }
    }

    // Get cell value as String (handles different cell types)
    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }

    // Get all data as 2D Object array (for TestNG DataProvider)
    public Object[][] getAllData() {
        int rowCount = getRowCount() - 1; // Exclude header row
        int colCount = getColumnCount();

        Object[][] data = new Object[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = getCellData(i, j);
            }
        }

        return data;
    }

    // Get data by column name
    public List<String> getColumnData(String columnName) {
        List<String> columnData = new ArrayList<>();

        // Find column index by name
        Row headerRow = sheet.getRow(0);
        int columnIndex = -1;

        for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
            if (getCellValueAsString(headerRow.getCell(i)).equals(columnName)) {
                columnIndex = i;
                break;
            }
        }

        if (columnIndex == -1) {
            System.out.println("Column not found: " + columnName);
            return columnData;
        }

        // Get all data from this column
        for (int i = 1; i < getRowCount(); i++) {
            columnData.add(getCellData(i, columnIndex));
        }

        return columnData;
    }

    // Close workbook
    public void close() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}