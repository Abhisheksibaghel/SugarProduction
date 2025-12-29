package org.example;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class DmrEntry {
    public static void FindElement(String key, String value,WebDriver driver)
    {
        driver.findElement(By.id(key)).sendKeys(value);
    }
    public static void FindElementClick(String key, WebDriver driver)
    {
        driver.findElement(By.id(key)).click();
    }
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://ssotest.rajasthan.gov.in/");
        driver.manage().window().maximize();
        driver.findElement(By.linkText("Login to RajSSO")).click();
        FindElement("cpBodyMain_cpBody_txt_Data1","nawal.sharma",driver);
        FindElement("cpBodyMain_cpBody_txt_Data2","Yashasv$$10",driver);
        Thread.sleep(7000);
        FindElementClick("cpBodyMain_cpBody_btn_Login",driver);
        FindElement("cpBodyMain_cpBody_txt_Data2","Yashasv$$10",driver);
        FindElementClick("cpBodyMain_cpBody_cbx_newsession",driver);
        FindElementClick("cpBodyMain_cpBody_btn_Login",driver);
        Thread.sleep(1000);
        FindElementClick("cpBody_dlApplications_LinkButton2_0",driver);
        Thread.sleep(1000);
//       driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/div/div/div/div/div/div/div/div/div/div/div[1]/div/div[2]/button[1]")).click();
        driver.findElement(By.cssSelector("button.btnDepartmentDiv")).click();
        Thread.sleep(1000);
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        jse.executeScript("window.scrollBy(0,500)");

        Thread.sleep(1000);
        driver.findElement(By.xpath("(//*[contains(text(), \"Click here\")])[10]")).click();
        Thread.sleep(3000);
        WebElement sidebar = driver.findElement(By.className("simplebar-content")); // or use correct class
        // Find the target element inside sidebar
        WebElement target = driver.findElement(By.xpath("//*[text()='Sugar Production']"));
        // Scroll the sidebar until the element is in view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", target);
        // Click the element
        target.click();
        WebElement Dmr = driver.findElement(By.xpath("//*[text()='DMR Entry']"));
        // Scroll the sidebar until the element is in view
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("arguments[0].scrollIntoView(true);", Dmr);
        // Click the element
        Dmr.click();
        Thread.sleep(500);
        driver.findElement(By.id("btnAddNew")).click();
//        driver.findElement(By.id("txtWeightment_DateNew")).click();
        WebElement dateField = driver.findElement(By.id("txtWeightment_DateNew"));
        dateField.sendKeys("03-12-2025");
        dateField.sendKeys(Keys.ENTER);
        driver.findElement(By.id("txtTotal_Opening_Bagasse")).sendKeys("10.20");
        driver.findElement(By.id("txtTOTAL_PRODUCTION_BAGASSE")).sendKeys("17.20");
        driver.findElement(By.id("txtTOTAL_CONSUMPTION_BAGASSE")).sendKeys("15.20");
        driver.findElement(By.id("txtTOTAL_SAVING_BAGASSE")).sendKeys("11.20");
        driver.findElement(By.id("txtTOTAL_AD_CONSUMPTION_BAGASSE")).sendKeys("10.20");
        driver.findElement(By.id("txtREASON_AD_CONSUMPTION_BAGASSE")).clear();
        driver.findElement(By.id("txtREASON_AD_CONSUMPTION_BAGASSE")).sendKeys(" Automation Testing");
        Thread.sleep(2000); // Wait for the page to load

        JavascriptExecutor jse1 = (JavascriptExecutor) driver;

        jse1.executeScript("window.scrollBy(0,300)");
        Thread.sleep(2000);

        driver.findElement(By.id("btnNext")).click();
        JavascriptExecutor jse2 = (JavascriptExecutor) driver;

        jse2.executeScript("window.scrollBy(0,200)");
        Thread.sleep(2000);

        driver.findElement(By.id("txtBRIX_LAST_MILL_JUICE")).sendKeys("14.01");
        driver.findElement(By.id("txtNO_OF_JUICE_TANKS")).sendKeys("12");
        driver.findElement(By.id("txtNO_OF_SUGAR_BAGS")).sendKeys("41");
        driver.findElement(By.id("txtPRESS_MUD_PERCENT")).sendKeys("41.01");
        driver.findElement(By.id("txtBAGASSE_POL_PERCENT")).sendKeys("24.01");
        driver.findElement(By.id("txtBAGASSE_MOISTURE_PERCENT")).sendKeys("91.01");
        WebElement dropdown = driver.findElement(By.id("ddlPAN_NO"));
        dropdown.sendKeys("2");
        WebElement dropdown1 = driver.findElement(By.id("ddlPAN_VARIETY"));
        dropdown1.sendKeys("C/4");
        driver.findElement(By.id("txtPAN_GALAN")).sendKeys("81.01");
        driver.findElement(By.id("txtPAN_PURITY")).sendKeys("71.01");
        driver.findElement(By.id("txtPAN_TIME")).sendKeys("11.01");
        WebElement dropdown2 = driver.findElement(By.id("ddlCHEK_VARIETY"));
        dropdown2.sendKeys("C/4");
//        driver.findElement(By.xpath("(//*[text()='C/4'])[2]")).click();
        driver.findElement(By.id("txtCHEK_PURITY")).sendKeys("91.01");
        driver.findElement(By.id("txtANALYSIS_REMARKS")).sendKeys("Testing");
        driver.findElement(By.id("btnSubmit")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("CaneCrushedInQuintal")).sendKeys("5002.12");
        Thread.sleep(2000);
        driver.findElement(By.id("btnSubmit")).click();
        Thread.sleep(2000);
//        driver.findElement(By.id("txt_NOTEDESCRIPTION")).sendKeys("Mill comment");

        driver.findElement(By.id("btnBack")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("btnBack")).click();
        Thread.sleep(2000);
        JavascriptExecutor jse3 = (JavascriptExecutor) driver;

        jse3.executeScript("window.scrollBy(0,400)");
        Thread.sleep(2000);

        driver.findElement(By.id("btnBack")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("btnNext")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("btnSubmit")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("btnSubmit")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("txt_NOTEDESCRIPTION")).sendKeys("Test Mill comment");
        Thread.sleep(2000);
        driver.findElement(By.id("btnSubmit")).click();
        Thread.sleep(2000);
        Thread.sleep(2000);
        driver.findElement(By.id("txtwatertemp")).sendKeys("10.30");
        WebElement dropdown3 = driver.findElement(By.id("ddlGATE_ID"));
        dropdown3.sendKeys("Fire Wood");
        driver.findElement(By.id("FUEL_CONSUMPTION")).sendKeys("523.30");
        driver.findElement(By.id("addRecordSecondSurvey")).click();
        Thread.sleep(100);
        JavascriptExecutor jse4 = (JavascriptExecutor) driver;

        jse4.executeScript("window.scrollBy(0,300)");
        Thread.sleep(1000);
        driver.findElement(By.id("btnSaveConfirm")).click();
        Thread.sleep(3000);

//       Juice Analysis--------
        driver.findElement(By.id("UnknownLoss")).sendKeys("85.36");
        driver.findElement(By.id("PressCakeWeight")).sendKeys("93.36");
        driver.findElement(By.id("PrimaryJuiceBX")).sendKeys("63.36");
        driver.findElement(By.id("PrimaryJuicePol")).sendKeys("96.36");
        driver.findElement(By.id("MixedJuiceBX")).sendKeys("96.21");
        driver.findElement(By.id("MixedJuicePol")).sendKeys("52.25");
        driver.findElement(By.id("LMJuiceBX")).sendKeys("9.36");
        driver.findElement(By.id("LMJuicePol")).sendKeys("9.25");
        driver.findElement(By.id("ClearJuiceBX")).sendKeys("5.55");
        driver.findElement(By.id("ClearJuicePol")).sendKeys("6.69");

        Thread.sleep(2000);
        driver.findElement(By.id("btnSubmit")).click();
        Thread.sleep(3000);
        JavascriptExecutor jse5 = (JavascriptExecutor) driver;

        jse5.executeScript("window.scrollBy(0,250)");
        Thread.sleep(2000);
        //Masseecuite analysis.
        driver.findElement(By.id("dgTime_ctl021_txtAMCCyNo")).sendKeys("50.2");
        driver.findElement(By.id("dgTime_ctl021_txtAMCPanNo")).sendKeys("754");
        driver.findElement(By.id("dgTime_ctl021_txtAMCTime")).sendKeys("10:32");
        driver.findElement(By.id("dgTime_ctl021_txtAMCGalNo")).sendKeys("32.3");
        driver.findElement(By.id("dgTime_ctl021_AMC1")).sendKeys("93.3");
        driver.findElement(By.id("dgTime_ctl021_AMC2")).sendKeys("56.3");
        driver.findElement(By.id("dgTime_ctl021_txtBMCCyNo")).sendKeys("96.3");
        driver.findElement(By.id("dgTime_ctl021_txtBMCPanNo")).sendKeys("83");
        driver.findElement(By.id("dgTime_ctl021_txtBMCTime")).sendKeys("12:20");
        driver.findElement(By.id("dgTime_ctl021_txtBMCGalNo")).sendKeys("96.3");
        driver.findElement(By.id("dgTime_ctl021_BMC1")).sendKeys("45.3");
        driver.findElement(By.id("dgTime_ctl021_BMC2")).sendKeys("53.3");
        Thread.sleep(3000);
        driver.findElement(By.id("btnEdit")).click();
        JavascriptExecutor jse6 = (JavascriptExecutor) driver;
        jse6.executeScript("window.scrollBy(0,100)");

        Thread.sleep(2000);
        driver.findElement(By.id("ddlREASON_ID")).sendKeys("Electrical");
        WebElement timeFrom = driver.findElement(By.id("txtTIME_From"));
        timeFrom.sendKeys("03-12-2025");
        timeFrom.sendKeys(Keys.TAB);
        timeFrom.sendKeys("10:20");
//        driver.findElement(By.id("txtTIME_From")).sendKeys("10-08-2025 20:20");
        WebElement timeTo = driver.findElement(By.id("txtTIME_TO"));
        timeTo.sendKeys("03-12-2025");
        timeTo.sendKeys(Keys.TAB);
        timeTo.sendKeys("20:20");
//        driver.findElement(By.id("")).sendKeys("12-08-2025 20:20");
        driver.findElement(By.id("txt_REMARK")).sendKeys("testing Mill closure entry");
        driver.findElement(By.id("addRecordSecondSurvey")).click();
        driver.findElement(By.id("btnSaveConfirm")).click();
        Thread.sleep(2000);
        WebElement MilltimeFrom = driver.findElement(By.id("TimeFrom"));
        MilltimeFrom.sendKeys("03-12-2025");
        MilltimeFrom.sendKeys(Keys.TAB);
        MilltimeFrom.sendKeys("10:20");
        Thread.sleep(2000);
//        driver.findElement(By.id("")).sendKeys("13-08-2025 10:20");
        WebElement WorktimeTo = driver.findElement(By.id("TimeTo"));
        WorktimeTo.sendKeys("03-12-2025");
        WorktimeTo.sendKeys(Keys.TAB);
        WorktimeTo.sendKeys("20:20");
//        driver.findElement(By.id("")).sendKeys("15-08-2025 10:20");
        driver.findElement(By.id("Remarks")).sendKeys("Mill working details remark");
        driver.findElement(By.id("addRecordSecondSurvey")).click();
        driver.findElement(By.id("btnNext")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("txt_DIRTCORRECTION")).sendKeys("52.32");
        driver.findElement(By.id("txt_TOTALMIXJUICE")).sendKeys("235.3");
        //
        Thread.sleep(2000);
        driver.findElement(By.id("btnSave")).click();
        Thread.sleep(2000);
        JavascriptExecutor jse7 = (JavascriptExecutor) driver;
        jse7.executeScript("window.scrollBy(0,200)");

        Thread.sleep(2000);
        driver.findElement(By.id("dgTime_ctl021_AMC1")).sendKeys("12.3");
        driver.findElement(By.id("dgTime_ctl021_AMC2")).sendKeys("3.3");
        driver.findElement(By.id("dgTime_ctl021_txtBMCCyNo")).sendKeys("15.6");
        driver.findElement(By.id("dgTime_ctl021_txtBMCPanNo")).sendKeys("5.9");
        driver.findElement(By.id("dgTime_ctl021_BMC1")).sendKeys("8.9");
        driver.findElement(By.id("dgTime_ctl021_BMC2")).sendKeys("2.6");
        Thread.sleep(1000);
        driver.findElement(By.id("dgTime_ctl021_BMC1")).sendKeys("6.3");
        driver.findElement(By.id("dgTime_ctl021_BMC2")).sendKeys("5.3");
        driver.findElement(By.id("dgTime_ctl021_BMC1")).sendKeys("5.6");
        Thread.sleep(1000);
        driver.findElement(By.id("dgTime_ctl021_BMC2")).sendKeys("2.6");
        driver.findElement(By.id("dgTime_ctl021_BMC1")).sendKeys("5.6");

        JavascriptExecutor jse8 = (JavascriptExecutor) driver;
        jse8.executeScript("window.scrollBy(0,100)");
        FindElementClick("btnNext",driver);
        Thread.sleep(2000);

        //Molasses Production Entry
        FindElement("ddlStorageSource","Tank-1",driver);
        FindElement("PrdQty","5000",driver);
        FindElementClick("addRecordSecondSurvey",driver);
        FindElementClick("btnNext",driver);
        Thread.sleep(2000);

        //Sugar Production Entry
        FindElement("ddlShiftId","A",driver);
        FindElement("ddlVarietyId","M-29",driver);
        FindElement("ddlGodaonNo","GODOWN NO.1-2",driver);
        Thread.sleep(2000);
        FindElement("txtSugarBaged","100",driver);
        FindElement("ddlPackingId","50kg",driver);
        FindElementClick("addSugarDetails",driver);
        Thread.sleep(2000);
        JavascriptExecutor jse9 = (JavascriptExecutor) driver;
        jse9.executeScript("window.scrollBy(0,100)");

        FindElementClick("btnSaveConfirm",driver);
        Thread.sleep(2000);
//Total Water Added Entry

        FindElement("txtTotalAddedWater","400",driver);
        FindElementClick("btnNext",driver);


















    }
}
