package Reuse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelFileManager {
    public XSSFWorkbook workbook;
    public Sheet sheet;

    public ExcelFileManager(String filePath , String sheetName)
    {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            workbook =new XSSFWorkbook(fileInputStream);
            sheet =workbook.getSheet(sheetName);
        }
        catch(Exception e )
        {
            e.printStackTrace();
        }
    }

    public ExcelFileManager(String filePath , int sheetInedx)
    {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            workbook =new XSSFWorkbook(fileInputStream);
            sheet= workbook.getSheetAt(sheetInedx);
        }
        catch(Exception e )
        {
            e.printStackTrace();
        }
    }
    public int getRowCount(){
        return sheet.getPhysicalNumberOfRows();
    }
    public int getColumnCount()
    {
        return sheet.getRow(0).getPhysicalNumberOfCells();
    }
public void changeSheet(String sheetName)
{
    sheet=workbook.getSheet(sheetName);
}
    public void changeSheet(int sheetName)
    {
        sheet=workbook.getSheetAt(sheetName);
    }
    public String getSpecificCellData(int rowNumber, int columnNumber)
    {
            Cell cell=sheet.getRow(rowNumber).getCell(columnNumber);
            DataFormatter formatter =new DataFormatter();
            return formatter.formatCellValue(cell);
    }
    public List<String[]> getRows(){
         List<String[]> data =new ArrayList<>();
         for(int i = 1 ; i< getRowCount();i++){
             String[] rowData=new String[getColumnCount()];
             for(int j = 0; j<rowData.length ;j++)
             {
                 rowData[j]=getSpecificCellData(i,j);
             }
             data.add(rowData);
         }
         return data;
    }
    public List<String> getHeadresName()
    {
        List<String> headersName = new ArrayList<>();

        try{
        for(int i=0 ; i<getColumnCount();i++)
        {
            headersName.add(getSpecificCellData(i,0));
        }
        return headersName;
        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }


    }

