import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class DBConnect {

        public static void main(String[] args) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection("http://localhost/phpmyadmin/index.php?route=/sql&db=e-pharmacy+management+system&table=prescription_table&pos=0", "root", "");
                System.out.println("connected");
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("select * from prescription_table");

                while (rs.next()) {
                    System.out.println("prescriptionID=" + rs.getInt(1) + " doctorName=" + rs.getString(2) + "patientName=" rs.getString(3));
                }
                conn.close();
            } catch (Exception s) {
                System.out.println(s);}
        }
    }




