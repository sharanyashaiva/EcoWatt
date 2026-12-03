
package ecowatt;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Locale;

public class ReportGenerator {

    public static void generate(
            String classroom,
            int lights,
            int fans,
            double onHours,
            double occupiedHours,
            double energy,
            double waste,
            double dailyBill,
            double monthlyBill,
            double savings) throws IOException {

        String date = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm:ss").format(new Date());

        String logo = "";
        File logoFile = new File(
                "D:/EcoWatt/src/ecowatt/vvce_logo.jpg");

        if (logoFile.exists()) {
            byte[] imageBytes = Files.readAllBytes(logoFile.toPath());
            String encoded = Base64.getEncoder()
                    .encodeToString(imageBytes);

            logo = "<img src='data:image/jpeg;base64,"
                    + encoded
                    + "' style='width:90px;height:90px;'>";
        }

        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html><html><head>");
        html.append("<meta charset='UTF-8'>");
        html.append("<title>EcoWatt Report</title>");

        html.append("<style>");
        html.append("body{font-family:Arial;background:#eeeeee;");
        html.append("padding:30px;color:#333;}");
        html.append(".report{background:white;max-width:750px;");
        html.append("margin:auto;padding:40px;border:1px solid #ddd;}");
        html.append(".header{text-align:center;");
        html.append("border-bottom:3px solid #d6ad55;padding-bottom:20px;}");
        html.append("h2{color:#555;font-size:18px;margin-top:30px;}");
        html.append("table{width:100%;border-collapse:collapse;margin-top:15px;}");
        html.append("td{padding:12px;border-bottom:1px solid #ddd;}");
        html.append("td:last-child{text-align:right;font-weight:bold;}");
        html.append(".highlight{background:#f8f1df;}");
        html.append(".footer{text-align:center;margin-top:40px;");
        html.append("font-size:12px;color:#777;}");
        html.append("@media print{body{background:white;padding:0;}");
        html.append(".report{border:none;}}");
        html.append("</style></head><body>");

        html.append("<div class='report'>");
        html.append("<div class='header'>");
        html.append(logo);
        html.append("<h1>EcoWatt</h1>");
        html.append("<h3>Smart Electricity Waste Detection System</h3>");
        html.append("<p>Vidyavardhaka College of Engineering, Mysuru</p>");
        html.append("<p><b>CLASSROOM ENERGY ANALYSIS REPORT</b></p>");
        html.append("</div>");

        html.append("<h2>1. Classroom Details</h2><table>");
        addRow(html, "Classroom", escape(classroom));
        addRow(html, "Number of Lights", String.valueOf(lights));
        addRow(html, "Number of Fans", String.valueOf(fans));
        addRow(html, "Appliance ON Hours", format(onHours) + " hours");
        addRow(html, "Occupied Hours", format(occupiedHours) + " hours");
        html.append("</table>");

        html.append("<h2>2. Energy Analysis</h2><table>");
        addRow(html, "Daily Energy Consumption", format(energy) + " kWh");
        html.append("<tr class='highlight'><td>Daily Energy Wastage</td><td>");
        html.append(format(waste)).append(" kWh</td></tr>");
        html.append("</table>");

        html.append("<h2>3. Electricity Cost Analysis</h2><table>");
        addRow(html, "Daily Electricity Bill", "Rs. " + format(dailyBill));
        addRow(html, "Monthly Electricity Bill", "Rs. " + format(monthlyBill));
        html.append("<tr class='highlight'><td>Potential Monthly Savings</td><td>");
        html.append("Rs. ").append(format(savings)).append("</td></tr>");
        html.append("</table>");

        html.append("<h2>4. Report Information</h2>");
        html.append("<p>Generated on: ").append(date).append("</p>");

        html.append("<div class='footer'>");
        html.append("<p>EcoWatt - Smart Electricity Waste Detection System</p>");
        html.append("<p>Estimated values based on user-entered data.</p>");
        html.append("<p>Assumed tariff: Rs. 8 per unit | Monthly calculation: 30 days</p>");
        html.append("</div>");

        html.append("</div></body></html>");

        File desktop = new File(
                System.getProperty("user.home"), "Desktop");

        if (!desktop.exists() && !desktop.mkdirs()) {
            throw new IOException("Unable to access Desktop folder.");
        }

        String fileName = "EcoWatt_Report_"
                + new SimpleDateFormat("yyyyMMdd_HHmmss")
                .format(new Date()) + ".html";

        File output = new File(desktop, fileName);

        Files.write(output.toPath(),
                html.toString().getBytes(StandardCharsets.UTF_8));

        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(output.toURI());
        } else {
            throw new IOException("Browser opening is not supported.");
        }
    }

    private static void addRow(
            StringBuilder html, String label, String value) {

        html.append("<tr><td>");
        html.append(label);
        html.append("</td><td>");
        html.append(value);
        html.append("</td></tr>");
    }

    private static String format(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static String escape(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
