import java.sql.*;

public class Display_std {
  public static void main( String[] args) {
      try {
          Class.forName("com.mysql.cj.jdbc.Driver");

          String mysqlURl = "jdbc:mysql://localhost:3306/advjava";
          String mysqlUsername = "root";
          String mysqlpassword = "root";

          Connection con = DriverManager.getConnection(mysqlURl, mysqlUsername, mysqlpassword);

          PreparedStatement smt = con.prepareStatement(
                  "CREATE TABLE IF NOT EXISTS students (" +
                          "Id INT, " +
                          "Name VARCHAR(30), " +
                          "Age INT" +
                          ")"
          );
          int stmt = smt.executeUpdate();

          PreparedStatement stm1 = con.prepareStatement("SELECT * from Students");

          ResultSet rs = stm1.executeQuery();
          while(rs.next())
          {
              System.out.print(rs.getInt("Id") + "\t");
              System.out.print(rs.getString("name") + "\t");
              System.out.print(rs.getInt("Age") + "\n");
          }
      } catch (ClassNotFoundException ex) {
          throw new RuntimeException(ex);
      } catch (SQLException e) {
          throw new RuntimeException(e);
      }
  }
}
