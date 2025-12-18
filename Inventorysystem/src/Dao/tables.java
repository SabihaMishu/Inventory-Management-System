package Dao;

import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author DFD
 */
public class tables {

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            st = con.createStatement();
            // st.executeUpdate("create table appuser(appuser_pk int AUTO_INCREMENT primary key ,Userrole varchar (50), Name varchar (200), Phone varchar (50),Email varchar(100), Password varchar(100),Address varchar(200), Status varchar(50))");
            //  st.executeUpdate("insert into appuser(Userrole, Name, Phone, Email, Password, Address, Status)values('Admin', 'Mishu', '01543430743', 'mishu@gmail.com', '1234', 'Mirpur, Dhaka', 'Active')");
            // st.executeUpdate("create table category(category_pk int AUTO_INCREMENT primary key , name varchar(200))");
            // st.executeUpdate("create table product(product_pk int AUTO_INCREMENT primary key , name varchar(200), quantity int , price int, description varchar(400), category_fk int)");
            //st.executeUpdate("create table customer(customer_pk int AUTO_INCREMENT primary key, name varchar(200), phone varchar(100), mail varchar(100))");
            st.executeUpdate("create table orderdetail(order_pk int AUTO_INCREMENT primary key, orderID varchar(200), customer_fk int, orderdate varchar(100), totalpaid int)");
            JOptionPane.showMessageDialog(null, "Table Created Successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {
                con.close();
                st.close();
            } catch (Exception e) {

            }
        }

    }
}
