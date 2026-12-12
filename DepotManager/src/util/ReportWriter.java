/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package util;

import model.Parcel;
import model.ParcelMap;
import model.Worker;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Writes the end-of-day report: collected parcels (and their fees, if
 * known), uncollected parcels, and summary counts/totals.
 *
 * Since the ParcelMap only tracks whether a parcel is collected (not the
 * fee it was collected for), the report recomputes each collected
 * parcel's fee afresh using {@link Worker#calculateFee}, via a
 * short-lived Worker instance, so the report and the live processing use
 * exactly the same, single formula.
 */
public final class ReportWriter {

    private ReportWriter() {
        // utility class: no instances
    }

    /**
     * Writes the end-of-day report to the given file, using UTF-8 encoding.
     * The report contains, in this order:
     *   - a heading line "=== END OF DAY REPORT ===";
     *   - a "COLLECTED PARCELS:" section listing each collected parcel's ID and
     *     fee (recalculated with Worker.calculateFee), or "(none)";
     *   - an "UNCOLLECTED PARCELS:" section listing each uncollected parcel's
     *     ID, weight, dimensions and days in depot, or "(none)";
     *   - a "SUMMARY:" section with the lines "Total parcels: [n]",
     *     "Collected: [n]", "Uncollected: [n]" and
     *     "Total fees collected: £[total]" (total rounded to 2 decimal places).
     *
     * @param filePath  path of the report file to write
     * @param parcelMap the parcels to report on
     * @throws IOException if the file cannot be written
     */
    public static void writeReport(String filePath, ParcelMap parcelMap) throws IOException {
        List<Parcel> parcels = parcelMap.getAllParcels();
        Worker worker = new Worker("Reporter");
        try (PrintWriter w = new PrintWriter(new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))){
        w.println("=== END OF DAY REPORT ===");
        w.println("COLLECTED PARCELS:");
        int totalUncollected=0;
        int totalCollected=0;
        double totalFees=0;
        		
        		for (Parcel parcel: parcels)
        		{
        			if (parcel.isCollected()==true)
        			{
        				w.println("ID: " + parcel.getId() + " | Fee " + worker.calculateFee(parcel));
        				totalFees+=worker.calculateFee(parcel);
        				totalCollected+=1;
        			}
        			}
    			if (totalCollected==0)
    			{
    				w.println("none");
        		}
        w.println("UNCOLLECTED PARCELS:");
        		for (Parcel parcel:parcels)
        		{
        			if (parcel.isCollected()==false)
        			{
        				w.println("ID: " + parcel.getId() + " | Weight: " + parcel.getWeight() + " | Dimensions: " + parcel.getLength() + " x " + parcel.getWidth() + " x " + parcel.getHeight() + " | Days In Depot: " + parcel.getDaysInDepot() );
        				totalUncollected+=1;
        			}
        		}
    			if (totalUncollected==0)
    			{
    				w.println("none");
    			}
        int totalParcels=totalCollected+totalUncollected;
        w.println("SUMMARY:");
        w.println("Total parcels: " + totalParcels);
        w.println("Collected: " + totalCollected);
        w.println("Uncollected: " +totalUncollected);
        w.println("Total fees collected: £" + String.format("%.2f", totalFees));
    }
    }
}
