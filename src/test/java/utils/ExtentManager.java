package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class ExtentManager {

    private static final Map<String, ExtentReports> EXTENTS = new HashMap<>();

    private ExtentManager() {
    }

    public static synchronized ExtentReports getInstance() {
        return getInstance(resolveReportName());
    }

    public static synchronized ExtentReports getInstance(String reportName) {
        String safeReportName = sanitizeReportName(reportName);
        if (!EXTENTS.containsKey(safeReportName)) {
            String reportPath = Path.of("test-output", safeReportName, safeReportName + "-report.html").toString();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setReportName(safeReportName + " Automation Report");
            sparkReporter.config().setDocumentTitle(safeReportName + " Test Results");

            ExtentReports extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Platform", "iOS");
            extent.setSystemInfo("Framework", "Appium + TestNG");
            EXTENTS.put(safeReportName, extent);
        }
        return EXTENTS.get(safeReportName);
    }

    public static synchronized void flushAll() {
        for (ExtentReports extent : EXTENTS.values()) {
            extent.flush();
        }
    }

    private static String resolveReportName() {
        String reportName = System.getProperty("report.name");
        if (reportName != null && !reportName.isBlank()) {
            return reportName;
        }

        String suiteFile = System.getProperty("surefire.suiteXmlFiles");
        if (suiteFile != null && !suiteFile.isBlank()) {
            String fileName = Path.of(suiteFile).getFileName().toString();
            String withoutExtension = fileName.endsWith(".xml")
                    ? fileName.substring(0, fileName.length() - 4)
                    : fileName;
            return withoutExtension
                    .replaceFirst("^testng-", "")
                    .replaceFirst("^testng", "")
                    .replace("-", " ")
                    .trim();
        }

        return "default";
    }

    private static String sanitizeReportName(String reportName) {
        String normalized = reportName == null ? "default" : reportName.trim();
        if (normalized.isEmpty()) {
            return "default";
        }
        return normalized.replaceAll("[^A-Za-z0-9]+", "-").replaceAll("^-|-$", "");
    }
}
