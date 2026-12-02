import java.util.ArrayList;

public class DuplicateDetector {
	
	// Rule 1: Same vendor & invoice number & amount (Strong Match)
	
	public static boolean sameInvoice(Transaction t1, Transaction t2) {
		
		return t1.getVendor().equalsIgnoreCase(t2.getVendor())
				&& t1.getInvoiceNumber().equalsIgnoreCase(t2.getInvoiceNumber())
				&& t1.getAmount() == t2.getAmount();		
	}
	
	// Rule 2: Same vendor & amount & date (Possible duplicate payment)
	
	public static boolean sameDetails(Transaction t1, Transaction t2) {
		
		return t1.getVendor().equalsIgnoreCase(t2.getVendor())
				&& t1.getAmount() == t2.getAmount()
				&& t1.getDate().equalsIgnoreCase(t2.getDate());
		
	}
	
	// Rule 3: Same transaction ID
	public static boolean sameId(Transaction t1, Transaction t2) {

	    return t1.getId().equalsIgnoreCase(t2.getId());
	}
	
	// Detect and Output potential duplicate transactions
	
	public static String detect(ArrayList<Transaction> transactions) {
		
		// Create a StringBuilder to store the duplicate detection report.
		StringBuilder report = new StringBuilder();
		
		report.append("=== Potential Duplicate Pairs ===\n");
		
		// Count potential duplicate pairs.
		int count =0;
		
		// Compare each transaction with subsequent transactions.
		for(int i=0; i<transactions.size(); i++) {
			for(int j=i+1; j<transactions.size(); j++) {
				
				Transaction t1 = transactions.get(i);
				Transaction t2 = transactions.get(j);
				
				if(sameInvoice(t1,t2) || sameDetails(t1,t2) || sameId(t1, t2)) {
					count++;
					
					// Append the duplicate pair number.
					// Update in v0.4 replacing System.out with report output.
					report.append("\n");
                    report.append("Potential Duplicate Pair ");
                    report.append(count);
                    report.append("\n");
					
                    // Append the corresponding risk flags.
                    if (sameInvoice(t1, t2)) {
                    	report.append("Flag: Matching invoice\n");
					}

					if (sameDetails(t1, t2)) {
						report.append("Flag: Matching transaction details\n");
					}
					if (sameId(t1, t2)) {
						report.append("Flag: Matching ID\n");
					}
				}
				
			}
		}
		// Append the total number of potential duplicate pairs.
        report.append("\n");
        report.append("Total Potential Duplicate Pairs ");
        report.append(count);
        report.append("\n");

        // Convert the StringBuilder into a String and return it.
        return report.toString();
	}
	

}
