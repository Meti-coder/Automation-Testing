package com.modus.usingexcel;

//Excel File --> Work Book --> Sheets --> Rows -->Cells

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadingDataFromEcel {
    public static void main(String[] args) throws IOException {

        //Excel File
//        FileInputStream file = new FileInputStream("C:\\Users\\1545\\Downloads\\SeleniumWebDriver\\SeleniumWbbDriver\\testdata\\data.xlsx");
        //Or
        FileInputStream file= new FileInputStream(System.getProperty("user.dir")+"\\testdata\\data.xlsx");

        //Work Book
        XSSFWorkbook workbook=new XSSFWorkbook(file);

        //Sheets
        XSSFSheet sheet = workbook.getSheet("Sheet1");    //XSSFSheet sheet = workbook.getSheetAt(0);

        int totalRows = sheet.getLastRowNum();
        System.out.println("Number of Rows "+totalRows);

        short totalCells = sheet.getRow(0).getLastCellNum();
        System.out.println("Number of Cells "+totalCells);

        for (int r=0;r<=totalRows;r++){     //Rows
            XSSFRow currentRow = sheet.getRow(r);
            for(int c=0;c<totalCells;c++){      //Cells
                XSSFCell cell = currentRow.getCell(c);
                System.out.print(cell.toString()+"\t");
            }
            System.out.println();
        }

        workbook.close();
        file.close();;
    }
}
