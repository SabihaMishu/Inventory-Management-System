
import Dao.ConnectionProvider;
import Dao.InventoryUtils;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import common.openPDF;
import java.io.FileOutputStream;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class ManageOrder extends javax.swing.JFrame {

    private int customerpk = 0;
    private int productpk = 0;
    private int finaltotalprice = 0;
    private String orderID = "";

    /**
     * Creates new form ManageOrder
     */
    public ManageOrder() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void Clearproductfields() {
        productpk = 0;
        txtproductname.setText("");
        txtproductprice.setText("");
        txtproductdescription.setText("");
        txtquantity.setText("");

    }

    public String GetuniqueId(String prefix) {
        return prefix + System.nanoTime();

    }

    public void refreshProductTable() {
        DefaultTableModel productmodel = (DefaultTableModel) tableproduct.getModel();
        productmodel.setRowCount(0); // Clear existing rows before reloading data

        try {
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();

            // Query to get product details with category info
            ResultSet rs = st.executeQuery("SELECT * FROM product INNER JOIN category ON product.category_fk = category.category_pk");

            while (rs.next()) {
                productmodel.addRow(new Object[]{
                    rs.getString("product_pk"), // Product Primary Key
                    rs.getString("name"), // Product Name
                    rs.getString("price"), // Product Price
                    rs.getString("quantity"), // Product Quantity
                    rs.getString("description"), // Product Description
                    rs.getString("category_fk"), // Category Foreign Key
                    rs.getString(8) // Category Name or Description (Ensure this is the correct column index in your query)
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error refreshing product table: " + e);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablecustomer = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableproduct = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablecart = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtcustomername = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtcustomerphone = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtcustomermail = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtproductname = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtproductprice = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtproductdescription = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtquantity = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        lblfinaltotalprice = new javax.swing.JLabel();
        btnsaveorderdetails = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Manage Order");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(376, 12, -1, -1));

        tablecustomer.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Phone No.", "Email"
            }
        ));
        tablecustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablecustomerMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablecustomer);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 97, 272, 182));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Customer List");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(77, 65, -1, -1));

        tableproduct.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Price", "Quantity", "Description", "Category ID", "Category Name"
            }
        ));
        tableproduct.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableproductMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tableproduct);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(303, 97, 376, 182));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Product List");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(473, 65, -1, -1));

        tablecart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product ID", "Name", "Quantity", "Price", "Description", "Sub Total"
            }
        ));
        tablecart.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablecartMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tablecart);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(702, 97, 305, 182));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Cart");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(809, 65, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Selected Customer :");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 297, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Name");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, -1, -1));
        getContentPane().add(txtcustomername, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 362, 255, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Phone No.");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 396, -1, -1));
        getContentPane().add(txtcustomerphone, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 418, 255, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Email");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 455, -1, -1));
        getContentPane().add(txtcustomermail, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 481, 239, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Selected Products :");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 300, -1, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("Product Name");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 350, -1, -1));
        getContentPane().add(txtproductname, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 370, 252, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("Product Price");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 410, -1, -1));
        getContentPane().add(txtproductprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 430, 252, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setText("Description");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 470, -1, -1));
        getContentPane().add(txtproductdescription, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 490, 252, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("Order Quantity");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 520, -1, -1));
        getContentPane().add(txtquantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, 252, -1));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(153, 0, 51));
        jButton1.setText("Add To Cart");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 340, 220, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel14.setText("Total Amount Tk :");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 400, -1, -1));

        lblfinaltotalprice.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblfinaltotalprice.setForeground(new java.awt.Color(255, 255, 255));
        lblfinaltotalprice.setText("0");
        getContentPane().add(lblfinaltotalprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 400, -1, -1));

        btnsaveorderdetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsaveorderdetails.setText("Save Order Details");
        btnsaveorderdetails.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveorderdetailsActionPerformed(evt);
            }
        });
        getContentPane().add(btnsaveorderdetails, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 470, 200, -1));

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setText("Reset");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(694, 531, 80, -1));

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setText("Close");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 531, 80, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/rsz_home_background.jpg"))); // NOI18N
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        // TODO add your handling code here:
        txtcustomername.setEditable(false);
        txtcustomerphone.setEditable(false);
        txtcustomermail.setEditable(false);

        txtproductname.setEditable(false);
        txtproductprice.setEditable(false);
        txtproductdescription.setEditable(false);

        DefaultTableModel model = (DefaultTableModel) tablecustomer.getModel();
        DefaultTableModel productmodel = (DefaultTableModel) tableproduct.getModel();

        try {
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from customer");

            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("customer_pk"), rs.getString("name"), rs.getString("phone"), rs.getString("mail")});
            }

            rs = st.executeQuery("select * from product inner join category on product.category_fk = category.category_pk");
            while (rs.next()) {
                productmodel.addRow(new Object[]{rs.getString("product_pk"), rs.getString("name"), rs.getString("price"), rs.getString("quantity"), rs.getString("description"), rs.getString("category_fk"), rs.getString(8)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_formComponentShown

    private void btnsaveorderdetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveorderdetailsActionPerformed
        // TODO add your handling code here:
        // Check if the total price is not 0 and a customer name is entered

        if (finaltotalprice != 0 && !txtcustomername.getText().equals("")) {
            orderID = GetuniqueId("Bill - ");  // Generate a unique order ID

            DefaultTableModel dtm = (DefaultTableModel) tablecart.getModel();

            // Check if the cart is not empty and update product quantities in the database
            if (tablecart.getRowCount() != 0) {
                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    try (Connection con = ConnectionProvider.getCon()) {
                        Statement st = con.createStatement();
                        // Update product quantity in the database
                        st.executeUpdate("UPDATE product SET quantity = quantity - " + Integer.parseInt(dtm.getValueAt(i, 2).toString())
                                + " WHERE product_pk = " + Integer.parseInt(dtm.getValueAt(i, 0).toString()));
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error updating product stock: " + e.getMessage());
                        return;  // Stop execution if stock update fails
                    }
                }
            }

            try {
                // Correct date format
                SimpleDateFormat myformat = new SimpleDateFormat("dd-MM-yyyy"); // Corrected date format
                Calendar cal = Calendar.getInstance();

                // Save order details into the database
                try (Connection con = ConnectionProvider.getCon(); PreparedStatement ps = con.prepareStatement("INSERT INTO orderdetail(orderID, customer_fk, orderdate, totalpaid) VALUES (?, ?, ?, ?)")) {
                    ps.setString(1, orderID); // Set Order ID
                    ps.setInt(2, customerpk); // Ensure customerpk is correctly set
                    ps.setString(3, myformat.format(cal.getTime())); // Use formatted date string
                    ps.setInt(4, finaltotalprice); // Total paid
                    ps.executeUpdate();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error saving order details: " + e.getMessage());
                return;  // Stop execution if order details save fails
            }

            try {
                // Create and generate the PDF receipt for the order
                SimpleDateFormat myformat = new SimpleDateFormat("dd-MM-yyyy");
                Calendar cal = Calendar.getInstance();
                com.itextpdf.text.Document doc = new com.itextpdf.text.Document();
                PdfWriter.getInstance(doc, new FileOutputStream(InventoryUtils.billpath + orderID + ".pdf"));
                doc.open();

                // Adding header and order details to the PDF
                doc.add(new Paragraph("                                         Inventory Management System\n"));
                doc.add(new Paragraph("   ***********************************************************************************************"));
                doc.add(new Paragraph("\tOrder ID: " + orderID + "\nDate: " + myformat.format(cal.getTime()) + "\nTotal Paid: " + finaltotalprice));
                doc.add(new Paragraph("   ***********************************************************************************************"));

                // Add table for product details in the PDF
                PdfPTable tb1 = new PdfPTable(5);
                tb1.addCell(new PdfPCell(new Phrase("Name")));
                tb1.addCell(new PdfPCell(new Phrase("Description")));
                tb1.addCell(new PdfPCell(new Phrase("Price per Unit")));
                tb1.addCell(new PdfPCell(new Phrase("Quantity")));
                tb1.addCell(new PdfPCell(new Phrase("Sub Total Price")));

                // Setting background color for the header row
                BaseColor backgroundColor = new BaseColor(255, 204, 51);
                tb1.getRow(0).getCells()[0].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[1].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[2].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[3].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[4].setBackgroundColor(backgroundColor);

                // Loop through the cart and add each product row to the PDF table
                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    tb1.addCell(tablecart.getValueAt(i, 1).toString());  // Product Name
                    tb1.addCell(tablecart.getValueAt(i, 4).toString());  // Product Description
                    tb1.addCell(tablecart.getValueAt(i, 3).toString());  // Price per Unit
                    tb1.addCell(tablecart.getValueAt(i, 2).toString());  // Quantity
                    tb1.addCell(tablecart.getValueAt(i, 5).toString());  // Sub Total Price
                }

                doc.add(tb1);
                doc.add(new Paragraph(" *************************************************************************************"));
                doc.add(new Paragraph("Thank you, Please Visit Again."));
                doc.close();

                // Open the generated PDF file
                openPDF.openByID(orderID);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error generating PDF: " + e.getMessage());
                return;  // Stop execution if PDF generation fails
            }

            // Hide the current window and open the ManageOrder screen
            setVisible(false);
            new ManageOrder().setVisible(true);

        } else {
            // Show an error message if no product is added to the cart or no customer is selected
            JOptionPane.showMessageDialog(null, "Please add some products to the cart or select a customer.");
        }

        /*   if (finaltotalprice != 0 && !txtcustomername.getText().equals("")) {
            orderID = GetuniqueId("Bill - ");  // Generate a unique order ID

            DefaultTableModel dtm = (DefaultTableModel) tablecart.getModel();

            // Check if the cart is not empty and update product quantities in the database
            if (tablecart.getRowCount() != 0) {
                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    try {
                        Connection con = ConnectionProvider.getCon();
                        Statement st = con.createStatement();
                        // Update product quantity in the database
                        st.executeUpdate("UPDATE product SET quantity = quantity - " + Integer.parseInt(dtm.getValueAt(i, 2).toString())
                                + " WHERE product_pk = " + Integer.parseInt(dtm.getValueAt(i, 0).toString()));
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error updating product stock: " + e.getMessage());
                        return;  // Stop execution if stock update fails
                    }
                }
            }
            try {
                // Correct date format
                SimpleDateFormat myformat = new SimpleDateFormat("dd-MM-yyyy");
                Calendar cal = Calendar.getInstance();
                // Format the date

                // Save order details into the database
                Connection con = ConnectionProvider.getCon();
                PreparedStatement ps = con.prepareStatement("INSERT INTO orderdetail(orderID, customer_fk, orderdate, totalpaid) VALUES (?, ?, ?, ?)");
                ps.setString(1, orderID); // Set Order ID
                ps.setInt(2, customerpk); // Ensure customerpk is correctly set
                ps.setString(3, myformat.format(cal.getTime())); // Use formatted date string
                ps.setInt(4, finaltotalprice); // Total paid
                ps.executeUpdate();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error saving order details: " + e.getMessage());
                return;  // Stop execution if order details save fails
            }

            try {
                // Create and generate the PDF receipt for the order
                Calendar cal = Calendar.getInstance();
                SimpleDateFormat myformat = new SimpleDateFormat("dd-MM-yyyy");
                com.itextpdf.text.Document doc = new com.itextpdf.text.Document();
                PdfWriter.getInstance(doc, new FileOutputStream(InventoryUtils.billpath + orderID + ".pdf"));
                doc.open();

                // Adding header and order details to the PDF
                doc.add(new Paragraph("                                Inventory Management System\n"));
                doc.add(new Paragraph(" *************************************************************************************"));
                doc.add(new Paragraph("\tOrder ID: " + orderID + "\nDate: " + myformat.format(cal.getTime()) + "\nTotal Paid: " + finaltotalprice));
                doc.add(new Paragraph(" *************************************************************************************"));

                // Add table for product details in the PDF
                PdfPTable tb1 = new PdfPTable(5);
                tb1.addCell(new PdfPCell(new Phrase("Name")));
                tb1.addCell(new PdfPCell(new Phrase("Description")));
                tb1.addCell(new PdfPCell(new Phrase("Price per Unit")));
                tb1.addCell(new PdfPCell(new Phrase("Quantity")));
                tb1.addCell(new PdfPCell(new Phrase("Sub Total Price")));

                // Setting background color for the header row
                BaseColor backgroundColor = new BaseColor(255, 204, 51);
                tb1.getRow(0).getCells()[0].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[1].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[2].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[3].setBackgroundColor(backgroundColor);
                tb1.getRow(0).getCells()[4].setBackgroundColor(backgroundColor);

                // Loop through the cart and add each product row to the PDF table
                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    tb1.addCell(tablecart.getValueAt(i, 1).toString());  // Product Name
                    tb1.addCell(tablecart.getValueAt(i, 4).toString());  // Product Description
                    tb1.addCell(tablecart.getValueAt(i, 3).toString());  // Price per Unit
                    tb1.addCell(tablecart.getValueAt(i, 2).toString());  // Quantity
                    tb1.addCell(tablecart.getValueAt(i, 5).toString());  // Sub Total Price
                }

                doc.add(tb1);
                doc.add(new Paragraph(" *************************************************************************************"));
                doc.add(new Paragraph("Thank you, Please Visit Again."));
                doc.close();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error generating PDF: " + e.getMessage());
                return;  // Stop execution if PDF generation fails
            }

// Open the generated PDF file
            openPDF.openByID(orderID);

// Hide the current window and open the ManageOrder screen
            setVisible(false);
            new ManageOrder().setVisible(true);

        } else {
            // Show an error message if no product is added to the cart or no customer is selected
            JOptionPane.showMessageDialog(null, "Please add some products to the cart or select a customer.");
        }*/

 /*   if (finaltotalprice != 0 && txtcustomername.getText().equals("")) {
            orderID = GetuniqueId("Bill - ");

            DefaultTableModel dtm = (DefaultTableModel) tablecart.getModel();
            if (tablecart.getRowCount() != 0) {
                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    try {
                        Connection con = ConnectionProvider.getCon();
                        Statement st = con.createStatement();
                        st.executeUpdate("update product set quantity = quantity - " + Integer.parseInt(dtm.getValueAt(i, 2).toString()) + " where product_pk = " + Integer.parseInt(dtm.getValueAt(i, 0).toString()));

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
            }
            try {
                SimpleDateFormat myformat = new SimpleDateFormat("dd-mm-yyyy");
                Calendar cal = Calendar.getInstance();
                Connection con = ConnectionProvider.getCon();
                PreparedStatement ps = con.prepareStatement("insert into orderdetail(orderID , customer_fk ,orderdate, totalpaid) values (?,?,?,?)");
                ps.setString(1, orderID);
                ps.setInt(2, customerpk);
                ps.setString(3, myformat.format(cal.getTime()));
                ps.setInt(4, finaltotalprice);
                ps.executeUpdate();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }

            //create document
            com.itextpdf.text.Document doc = new com.itextpdf.text.Document();
            try {
                SimpleDateFormat myformat = new SimpleDateFormat("dd-mm-yyyy");
                Calendar cal = Calendar.getInstance();
                PdfWriter.getInstance(doc, new FileOutputStream(InventoryUtils.billpath + "" + orderID + ".pdf"));
                doc.open();
                Paragraph projectname = new Paragraph("                                Inventory Management System\n");
                doc.add(projectname);
                Paragraph starline = new Paragraph(" *************************************************************************************");
                doc.add(starline);
                Paragraph details = new Paragraph("\tOrder ID : " + orderID + "\nDate : " + myformat.format(cal.getTime()) + "\nTotal Paid: " + finaltotalprice);
                doc.add(details);
                doc.add(starline);
                PdfPTable tb1 = new PdfPTable(5);
                PdfPCell namecell = new PdfPCell(new Phrase("Name"));
                PdfPCell descriptioncell = new PdfPCell(new Phrase("Description"));
                PdfPCell pricecell = new PdfPCell(new Phrase("Price per Unit"));
                PdfPCell quantitycell = new PdfPCell(new Phrase("Quantity"));
                PdfPCell subtotalpricecell = new PdfPCell(new Phrase("Sub Total Price"));

                BaseColor backgroundColor = new BaseColor(255, 204, 51);
                namecell.setBackgroundColor(backgroundColor);
                descriptioncell.setBackgroundColor(backgroundColor);
                pricecell.setBackgroundColor(backgroundColor);
                quantitycell.setBackgroundColor(backgroundColor);
                subtotalpricecell.setBackgroundColor(backgroundColor);

                tb1.addCell(namecell);
                tb1.addCell(descriptioncell);
                tb1.addCell(pricecell);
                tb1.addCell(quantitycell);
                tb1.addCell(subtotalpricecell);

                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    tb1.addCell(tablecart.getValueAt(i, 1).toString());
                    tb1.addCell(tablecart.getValueAt(i, 4).toString());
                    tb1.addCell(tablecart.getValueAt(i, 3).toString());
                    tb1.addCell(tablecart.getValueAt(i, 2).toString());
                    tb1.addCell(tablecart.getValueAt(i, 5).toString());
                }

                doc.add(tb1);
                doc.add(starline);
                Paragraph thnksmsg = new Paragraph("Thank you, Please Visit Again.");
                doc.add(thnksmsg);
                //open PDF
                openPDF.opnebyID(orderID);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
            doc.close();
            setVisible(false);
            new ManageOrder().setVisible(true);

        } else {
            JOptionPane.showMessageDialog(null, " Please add some product to cart or select customer");

        }*/
    }//GEN-LAST:event_btnsaveorderdetailsActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        setVisible(false);
        new ManageOrder().setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        setVisible(false);

    }//GEN-LAST:event_jButton4ActionPerformed

    private void tablecustomerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablecustomerMouseClicked
        // TODO add your handling code here:
        int index = tablecustomer.getSelectedRow();
        TableModel model = tablecustomer.getModel();
        String id = model.getValueAt(index, 0).toString();
        customerpk = Integer.parseInt(id);

        String name = model.getValueAt(index, 1).toString();
        txtcustomername.setText(name);

        String phone = model.getValueAt(index, 2).toString();
        txtcustomerphone.setText(phone);

        String email = model.getValueAt(index, 3).toString();
        txtcustomermail.setText(email);
    }//GEN-LAST:event_tablecustomerMouseClicked

    private void tableproductMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableproductMouseClicked
        // TODO add your handling code here:
        int index = tableproduct.getSelectedRow();
        TableModel model = tableproduct.getModel();
        String id = model.getValueAt(index, 0).toString();
        productpk = Integer.parseInt(id);

        String productname = model.getValueAt(index, 1).toString();
        txtproductname.setText(productname);

        String productprice = model.getValueAt(index, 2).toString();
        txtproductprice.setText(productprice);

        String productdescription = model.getValueAt(index, 4).toString();
        txtproductdescription.setText(productdescription);

    }//GEN-LAST:event_tableproductMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String noofunits = txtquantity.getText();

        if (!noofunits.equals("")) {
            String productname = txtproductname.getText();
            String productdescription = txtproductdescription.getText();
            String productprice = txtproductprice.getText();

            int totalprice = Integer.parseInt(noofunits) * Integer.parseInt(productprice);

            int checkstock = 0;
            int checkproductalreadyexistincart = 0;

            try {
                Connection con = ConnectionProvider.getCon();
                Statement st = con.createStatement();

                // Check stock in the database
                ResultSet rs = st.executeQuery("SELECT * FROM product WHERE product_pk = " + productpk);
                if (rs.next()) {
                    int availableStock = rs.getInt("quantity");
                    if (availableStock >= Integer.parseInt(noofunits)) {
                        checkstock = 1;
                    } else {
                        JOptionPane.showMessageDialog(null, "Product is Out of Stock. Only " + availableStock + " left.");
                        return; // Stop execution if stock is insufficient
                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
                return;
            }

            if (checkstock == 1) {
                DefaultTableModel dtm = (DefaultTableModel) tablecart.getModel();

                // Check if the product already exists in the cart
                for (int i = 0; i < dtm.getRowCount(); i++) {
                    if (Integer.parseInt(dtm.getValueAt(i, 0).toString()) == productpk) {
                        checkproductalreadyexistincart = 1;
                        JOptionPane.showMessageDialog(null, "Product already exists in the cart.");
                        return;
                    }
                }

                // Add to cart and update quantity
                if (checkproductalreadyexistincart == 0) {
                    dtm.addRow(new Object[]{productpk, productname, noofunits, productprice, productdescription, totalprice});

                    try {
                        Connection con = ConnectionProvider.getCon();
                        Statement st = con.createStatement();

                        // Update database quantity
                        st.executeUpdate("UPDATE product SET quantity = quantity - " + Integer.parseInt(noofunits) + " WHERE product_pk = " + productpk);

                        JOptionPane.showMessageDialog(null, "Added Successfully");

                        // Refresh the product table to show updated quantities
                        refreshProductTable();
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }

                    // Update final total price
                    finaltotalprice += totalprice;
                    lblfinaltotalprice.setText(String.valueOf(finaltotalprice));

                    // Clear input fields
                    Clearproductfields();
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Quantity and Product fields are required.");
        }

        /*String noofunits = txtquantity.getText();

        if (!noofunits.equals("")) {
            String productname = txtproductname.getText();
            String productdescription = txtproductdescription.getText();
            String productprice = txtproductprice.getText();

            int totalprice = Integer.parseInt(txtquantity.getText()) * Integer.parseInt(productprice);

            int checkstock = 0;
            int checkproductalreadyexistincart = 0;

            try {
                Connection con = ConnectionProvider.getCon();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("select * from product where product_pk = " + productpk + "");
                while (rs.next()) {
                    if (rs.getInt("quantity") >= Integer.parseInt(noofunits)) {
                        checkstock = 1;
                    } else {
                        JOptionPane.showMessageDialog(null, "Product is Out of Stock. Only  " + rs.getInt("quantity") + "  Left");
                    }
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }

            DefaultTableModel dtm = (DefaultTableModel) tablecart.getModel();
            if (tablecart.getRowCount() != 0) {
                for (int i = 0; i < tablecart.getRowCount(); i++) {
                    try {
                        Connection con = ConnectionProvider.getCon();
                        Statement st = con.createStatement();
                        st.executeUpdate("update product set quantity = quantity - " + Integer.parseInt(dtm.getValueAt(i, 2).toString()) + " where product_pk = " + Integer.parseInt(dtm.getValueAt(i, 0).toString()));

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
            }

            if (checkstock == 1) {
                DefaultTableModel Model = (DefaultTableModel) tablecart.getModel();
                if (tablecart.getRowCount() != 0) {
                    for (int i = 0; i < tablecart.getRowCount(); i++) {
                        if (Integer.parseInt(Model.getValueAt(i, 0).toString()) == productpk) {
                            checkproductalreadyexistincart = 1;
                            JOptionPane.showMessageDialog(null, "Product is Already exists in cart");
                        }
                    }
                }
                if (checkproductalreadyexistincart == 0) {
                    Model.addRow(new Object[]{productpk, productname, noofunits, productprice, productdescription, totalprice});
                    finaltotalprice = finaltotalprice + totalprice;
                    lblfinaltotalprice.setText(String.valueOf(finaltotalprice));
                    JOptionPane.showMessageDialog(null, "Added Successfully");
                }
                Clearproductfields();
            }

        } else {
            JOptionPane.showMessageDialog(null, "No of quantity and Product Fields is required");
        }
         */
    }//GEN-LAST:event_jButton1ActionPerformed

    private void tablecartMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablecartMouseClicked
        // TODO add your handling code here:

        // Get the selected row index from the cart table
        int index = tablecart.getSelectedRow();

        // Confirm if the user wants to remove the product from the cart
        int a = JOptionPane.showConfirmDialog(null, "Do you want to remove this product?", "Select", JOptionPane.YES_NO_OPTION);

        if (a == 0) { // If YES is selected
            TableModel model = tablecart.getModel();

            // Retrieve necessary values from the selected row
            int productpk = Integer.parseInt(model.getValueAt(index, 0).toString()); // Product Primary Key
            int noofunits = Integer.parseInt(model.getValueAt(index, 2).toString()); // Quantity in cart
            String subtotal = model.getValueAt(index, 5).toString(); // Subtotal (to adjust the final price)

            // Update the final total price
            finaltotalprice -= Integer.parseInt(subtotal);
            lblfinaltotalprice.setText(String.valueOf(finaltotalprice));

            // Update the product quantity in the database (add back the removed quantity)
            try {
                Connection con = ConnectionProvider.getCon();
                Statement st = con.createStatement();

                // Restore the product quantity in the database
                st.executeUpdate("UPDATE product SET quantity = quantity + " + noofunits + " WHERE product_pk = " + productpk);

                // Remove the row from the cart table
                ((DefaultTableModel) tablecart.getModel()).removeRow(index);

                // Optionally, refresh the product table to show updated stock
                refreshProductTable();

                JOptionPane.showMessageDialog(null, "Product removed from cart and stock restored.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }

        /*int index = tablecart.getSelectedRow();
        int a = JOptionPane.showConfirmDialog(null, "Do you want to remove this product?", "Select", JOptionPane.YES_NO_OPTION);
        if (a == 0) {
            TableModel model = tablecart.getModel();
            String subtotal = model.getValueAt(index, 5).toString();
            finaltotalprice = finaltotalprice - Integer.parseInt(subtotal);
            lblfinaltotalprice.setText(String.valueOf(finaltotalprice));
            ((DefaultTableModel) tablecart.getModel()).removeRow(index);

        }
         */

    }//GEN-LAST:event_tablecartMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ManageOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManageOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManageOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManageOrder.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManageOrder().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnsaveorderdetails;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblfinaltotalprice;
    private javax.swing.JTable tablecart;
    private javax.swing.JTable tablecustomer;
    private javax.swing.JTable tableproduct;
    private javax.swing.JTextField txtcustomermail;
    private javax.swing.JTextField txtcustomername;
    private javax.swing.JTextField txtcustomerphone;
    private javax.swing.JTextField txtproductdescription;
    private javax.swing.JTextField txtproductname;
    private javax.swing.JTextField txtproductprice;
    private javax.swing.JTextField txtquantity;
    // End of variables declaration//GEN-END:variables
}
