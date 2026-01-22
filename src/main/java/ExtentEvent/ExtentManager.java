package ExtentEvent;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
 private static ExtentReports extent;
 private static final String reportPath=System.getProperty("user.dir")+"/reports/ExtentReport.html" ;
 
 public static ExtentReports getExtent() {
	 if(extent==null) {
	 ExtentSparkReporter spark=new ExtentSparkReporter(reportPath);
	 spark.config().setReportName("Automation Test Report");
	 spark.config().setDocumentTitle("Test Execution Report");
	 
	 extent=new ExtentReports();
	 extent.attachReporter(spark);
	 extent.setSystemInfo("Reporter", "Manimeakala");
	 extent.setSystemInfo("Environment", "QA");
	 
	 }
	return extent;
 }
}
