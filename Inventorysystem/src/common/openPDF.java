
package common;

import Dao.InventoryUtils;
import java.io.File;
import javax.swing.JOptionPane;

/**
 *
 * @author DFD
 */
public class openPDF {
     // This method will open the PDF based on the orderID.
    public static void openByID(String id) {
        try {
            File pdfFile = new File(InventoryUtils.billpath + id + ".pdf");
            if (pdfFile.exists()) {
                // Open PDF file with the default program associated with PDF files
                Process p = Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + pdfFile.getAbsolutePath());
            } else {
                JOptionPane.showMessageDialog(null, "File does not exist.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error opening file: " + e.getMessage());
        }
    }
    
}
