package utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import lombok.extern.slf4j.Slf4j;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Slf4j
public class ExcelUtil {


    public static List<Map<String, String>> readAllDataOfSheet(String filePath, String sheetName) {
        List<Map<String, String>> dataList = new ArrayList<>();

        try (FileInputStream fileInputStream = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
//                log.info("Sheet {} not found!", sheetName);
                return dataList; // Return empty list
            }

            List<String> columnNames = getColumns(sheet);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue; // Skip empty rows

                Map<String, String> rowData = new LinkedHashMap<>(); // Maintain insertion order
                for (int j = 0; j < columnNames.size(); j++) {
                    Cell cell = row.getCell(j);
                    String cellValue = getCellValueAsString(cell).trim();
                    rowData.put(columnNames.get(j), cellValue);
                }

                dataList.add(rowData);
            }
        } catch (IOException e) {
//            log.info(e.getMessage());
        }
        return dataList;

    }

    private static List<String> getColumns(Sheet sheet) {
        Row headerRow = sheet.getRow(0);
        List<String> columns = new ArrayList<>();
        for (Cell cell : headerRow) {
            columns.add(getCellValueAsString(cell).trim());
        }
        return columns;
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();  // For text cells
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {  // Check if it's a date
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    return sdf.format(cell.getDateCellValue());
                } else {
                    return String.valueOf((long) cell.getNumericCellValue()); // Convert numeric to String
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue()); // For boolean values
            case FORMULA:
                return cell.getCellFormula(); // Returns formula as text
            case BLANK:
                return ""; // Handle empty cells
            default:
                return "UNKNOWN";
        }
    }


    public static void main(String[] args) {
        String excelFilePath = "src/test/resources/testData/testExcel1.xlsx";
        String sheetName = "SheetA";
        List<Map<String, String>> data = readAllDataOfSheet(excelFilePath, sheetName);
        System.out.printf(data.toString());
    }
}
