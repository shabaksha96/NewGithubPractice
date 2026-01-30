package selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {
	public static void main(String[] args) throws IOException {
		
		
		FileInputStream file=new FileInputStream("/Users/shabeerbaksha/SDET/WebDriverSelenium/TestData/dataaa.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook (file);
		XSSFSheet sheet=workbook.getSheet("Sheet 1"); // XSSFSheet sheet=workbook.getSheetAt(0);
		int totalRows=sheet.getLastRowNum();
		int totalCells=sheet.getRow(1). getLastCellNum();
		System.out.println("number of rows:"+ totalRows); //5
		System.out.println("number of cells: "+ totalCells); //4
		
		for (int r=0; r <=totalRows; r++)
		{
			XSSFRow currentRow=sheet.getRow(r);
		
			for (int c=0; c<totalCells;c++)
			{
				XSSFCell cell=currentRow.getCell(c);
				System.out.println(cell.toString());
			}
			//System.out.println();
		}
		workbook.close();
		file.close();
		
		
		/*WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		*/
	}

}
