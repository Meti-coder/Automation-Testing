package com.modus.utility;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtils {

    public static FileInputStream fi;
    public static FileOutputStream fo;
    public static XSSFWorkbook workbook;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;
//    public static CellStyle style;

    public static int getRowCount(String xlfile, String xlsheet) throws IOException {
        fi =new FileInputStream(xlfile);
        workbook=new XSSFWorkbook(fi);
        sheet=workbook.getSheet(xlsheet);
        int lastRowNum = sheet.getLastRowNum();
        workbook.close();
        fi.close();
        return lastRowNum;
    }

    public static int getCellCount(String xlfile,String xlsheet, int rownum) throws IOException {
        fi = new FileInputStream(xlfile);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(xlsheet);
        short lastCellNum = sheet.getRow(rownum).getLastCellNum();
        workbook.close();
        fi.close();
        return lastCellNum;
    }

    public static String getCellData(String xlfile, String xlsheet, int rownum, int cellnum) throws IOException {
        fi=new FileInputStream(xlfile);
        workbook=new XSSFWorkbook(fi);
        sheet=workbook.getSheet(xlsheet);
        cell = sheet.getRow(rownum).getCell(cellnum);
        String data ;
        try{
//            data=cell.toString();

            DataFormatter formatter=new DataFormatter();
            data= formatter.formatCellValue(cell);

        }catch (Exception ex){
            data="";
        }
        workbook.close();
        fi.close();
        return data;
    }

    public static void setCellData(String xlfile, String xlsheet, int rownum, int cellnum, String data) throws IOException {
        fi=new FileInputStream(xlfile);
        workbook=new XSSFWorkbook();
        sheet=workbook.getSheet(xlsheet);
        row=sheet.getRow(rownum);
        cell=row.createCell(cellnum);
        cell.setCellValue(data);
        fo=new FileOutputStream(xlfile);
        workbook.write(fo);
        workbook.close();
        fi.close();
        fo.close();
    }
}
