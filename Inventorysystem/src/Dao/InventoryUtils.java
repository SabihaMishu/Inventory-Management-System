
package Dao;
import java.io.File;
/**
 *
 * @author DFD
 */
public class InventoryUtils {
     // Change the path to a more flexible location or make sure the folder exists.
     public static String billpath = "E:\\Bills\\";  // You can modify this to a more appropriate directory if needed

    // Ensure the bill path exists, or create the directory if it doesn't
    static {
        File billDirectory = new File(billpath);
        if (!billDirectory.exists()) {
            boolean created = billDirectory.mkdirs(); // Creates the directory if it doesn't exist
            if (created) {
                System.out.println("Bill directory created at: " + billpath);
            } else {
                System.out.println("Failed to create Bill directory.");
            }
        }
    }
    
}


