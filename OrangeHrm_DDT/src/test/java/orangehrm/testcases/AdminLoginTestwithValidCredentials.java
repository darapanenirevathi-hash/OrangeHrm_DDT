package orangehrm.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangehrm.library.LoginPage;
import utils.AppUtils;
import utils.XLUtils;

public class AdminLoginTestwithValidCredentials  extends  AppUtils
{
	
	String datafile = "C:\\selenium lab work\\Practice_Selenium\\OrangeHRM_DDT\\TestDataFiles\\TestData.xlsx";
	String datasheet = "Login_Valid_Data";
	int rowcount;
	
	String uid,pwd;
	
	@Test
	public void checkAdminLogin() throws Exception 
	{
			
			LoginPage lp = new LoginPage();
			
			rowcount = XLUtils.getRowCount(datafile, datasheet);
			
			for(int i=1;i<=rowcount;i++)    // looping all rows in the sheet and doing below operations like reading data, passing data and validating to Excel sheets.
			{
				
				// 1) read data from Excel sheets
				
				uid = XLUtils.getStringData(datafile, datasheet, i, 0);
				pwd = XLUtils.getStringData(datafile, datasheet, i, 1);
				
				//2) passing above data into application
				
				lp.login(uid, pwd);
				boolean res = lp.isAdminModuleDisplayed();
				
				//3)Perform validation
				
				Assert.assertTrue(res);
				if(res)
				{
					XLUtils.setPass(datafile, datasheet, i, 2);
				}else
				{
					XLUtils.setFail(datafile, datasheet, i, 2);
				}
				
				
			}
		}
		

		
		
	}


