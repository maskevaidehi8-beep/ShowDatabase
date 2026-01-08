import java.sql.*;


public class ShowDB{
    public static void main(String[] args) {
        String oracleDriver="oracle.jdbc.driver.OracleDriver";
        String oracleUrl="jdbc:oracle:thin:@localhost:1521:XE";
        String userName="system";
        String password="Ir0nm@n8";

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try{
            Class.forName(oracleDriver);

            con = DriverManager.getConnection(oracleUrl,userName,password);
            stmt = con.createStatement();
            String sql = "select * from Students";
            rs = stmt.executeQuery(sql);

            System.out.printf("%-5s %-20s %-5s%n","ROLLNO","NAME","AGE");
            System.out.println("---------------------------------------");

            while(rs.next()){
                int RollNo = rs.getInt(1);
                String name = rs.getString(2);
                int age = rs.getInt(3);

                System.out.printf("%-5s %-20s %-5s%n",RollNo,name,age);
            }

        }catch(ClassNotFoundException e) {
            System.out.println("Oracle jdbc driver not found!!");
            e.printStackTrace();
        }catch (SQLException e){
            System.out.println("Database error occured!!");
            e.printStackTrace();
        }finally {
            try{
                if (rs != null)
                    rs.close();
                if (stmt != null)
                    stmt.close();
                if(con != null)
                    con.close();
            }catch (SQLException e){
                e.printStackTrace();
            }
        }
    }
}