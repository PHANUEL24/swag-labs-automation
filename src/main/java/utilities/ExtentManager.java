package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.IOException;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() throws IOException {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/AutomationReport.html");
            reporter.loadXMLConfig("src/test/resources/extent-config.xml");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
