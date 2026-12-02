

import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Exports audit analysis results to external files.
 *
 * @version 0.4
 */
public class ReportExporter {

    /**
     * Exports transaction records and summary statistics,
     *
     * @param transactions the original transaction list
     * @param sortedTransactions transactions sorted by risk score
     * @param total the total transaction amount
     * @param max the largest transaction amount
     * @param ave the average transaction amount
     * @param count the number of transactions above $5000
     * @param highCount the number of high-risk transactions
     * @param mediumCount the number of medium-risk transactions
     * @param lowCount the number of low-risk transactions
     * @param duplicateReport the duplicate detection report
     * @throws IOException if the report cannot be written
     */
    public static void exportTextReport(
            ArrayList<Transaction> transactions,
            ArrayList<Transaction> sortedTransactions,
            double total,
            double max,
            double ave,
            int count,
            int highCount,
            int mediumCount,
            int lowCount,
            String duplicateReport) throws IOException {

        // Create an output directory.
        File Folder = new File("output");
        if (!Folder.exists()) {
            Folder.mkdirs();
        }
       
        // Define the output file path.
        File outputFile =
                new File(Folder, "audit_report.txt");

        // Open the file and automatically close it after operation.
        try (PrintWriter writer = new PrintWriter(outputFile)) {

            // Section 1: Original transactions
            writer.println("===== AuditPrism =====");

            for (Transaction t : transactions) {
                writer.println(t);
            }

            writer.println();

            // Section 2: Audit summary
            writer.println("=== Audit Summary ===");

            writer.println("Transactions: " + transactions.size());
            writer.printf("Total Amount: $%.2f%n", total);
            writer.printf("Largest Transaction: $%.2f%n", max);
            writer.printf("Average Transaction: $%.2f%n", ave);
            writer.println("Above $5000 Transaction: " + count);
            writer.println();
            
            // Section 3: Duplicate detection report.
            writer.print(duplicateReport);
            writer.println();

            // Section 4: Audit risk reports
            writer.println("=== Audit Risk Reports ===");

            // Write column headers.
            writer.printf("%-10s %-22s %12s %8s %10s%n",
                "ID", "Vendor", "Amount", "Score", "Risk");

            // Write transactions sorted by risk score.
            for (Transaction t : sortedTransactions) {
                String level = RiskScorer.getRiskLevel(t);
                writer.printf("%-10s %-22s $%11.2f %8d %10s%n",
                    t.getId(),
                    t.getVendor(),
                    t.getAmount(),
                    t.getRiskScore(),
                    level
                );
            }
            writer.println();

            // Section 5: Audit risk summary
            writer.println("=== Audit Risk Summary ===");
            writer.println("Total Transactions: " + transactions.size());
            writer.println("High Risk: " + highCount);
            writer.println("Medium Risk: " + mediumCount);
            writer.println("Low Risk: " + lowCount);

            // Check for file output errors.
            if (writer.checkError()) {
                throw new IOException(
                    "Failed to write audit report"
                );
            }
        }

        // Display a confirmation message.
        System.out.println();
        System.out.println("Audit report exported to: " + outputFile.getPath());
    }

}
