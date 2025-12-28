package orangehrm.testcases;

import java.io.IOException;
import java.util.logging.Logger;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangehrm.library.LoginPage;
import utils.AppUtils;
import utils.XLUtils;

public class AdminLoginwithInvalidCredentials extends AppUtils
{
	
	String datafile = "C:\\selenium lab work\\Practice_Selenium\\OrangeHRM_DDT\\TestDataFiles\\TestData.xlsx";
	String datasheet = "Login_Invalid_Data";
	int rowcount;
	
	String uid,pwd;
   @Test
	public void CheckAdminLogin() throws Exception
	
	{
	   LoginPage lp = new LoginPage();
		
		rowcount = XLUtils.getRowCount(datafile, datasheet);
		for(int i=1;i<=rowcount;i++)
		{
			
			uid = XLUtils.getStringData(datafile, datasheet, i, 0);
			pwd = XLUtils.getStringData(datafile, datasheet, i, 1);
			lp.login(uid, pwd);
			boolean res = lp.isErrMsgDisplayed();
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
