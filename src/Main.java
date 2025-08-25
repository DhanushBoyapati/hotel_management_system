//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class Main {
//    public static void main(String[] args) {
////        // Database URL
////        String url = "jdbc:mysql://localhost:3306/Student";
////
////        // Database credentials
////        String username = "root";   // your MySQL username
////        String password = "Dhanush@007";  // your MySQL password
////
////        // Establish the connection
////        try (Connection connection = DriverManager.getConnection(url, username, password)) {
////            System.out.println("✅ Connected to the database.");
////
////            // Perform database operations here
////
////        } catch (SQLException e) {
////            System.err.println("❌ Connection failed: " + e.getMessage());
////        }
////
//        import java.io.*;
//
//        public class Main {
//            public static void main(String[] args) {
//                try {
//                    FileReader fr = new FileReader("test.txt"); // might not exist
//                    BufferedReader br = new BufferedReader(fr);
//
//                    String line;
//                    while ((line = br.readLine()) != null) {
//                        System.out.println(line);
//                    }
//
//                    br.close();
//                } catch (IOException e) {
//                    System.out.println("❌ I/O Error occurred: " + e.getMessage());
//                }
//            }
//        }
//
//
//    }
//}

//import java.sql.*;

//public class Main {
//    public static void main(String[] args) {
//        Connection con = null; // Declare outside so it's accessible in both try blocks
//        try {
//            // Step 1: Load Driver (optional in JDBC 4+)
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            // Step 2: Establish connection
//            con = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/student", "root", "Dhanush@007");
//
//            System.out.println("✅ Connected to Database!");
//        } catch (Exception e) {
//            System.out.println("Connection Error: " + e.getMessage());
//        }
//
//        try {
//            // Step 3: Use the same connection
//            Statement stmt = con.createStatement();
//
//            // Wrong table name "student" → will throw SQLException
//            ResultSet rs = stmt.executeQuery("SELECT * FROM emp");
//            while (rs.next()) {
//                System.out.println(rs.getInt("id") + " " + rs.getString("nam"));
//            }
//            rs.close();
//            stmt.close();
//
//        } catch (SQLException e) {
//            System.out.println("❌ SQL Exception Caught!");
//            System.out.println("Error Message: " + e.getMessage());
//            System.out.println("SQL State: " + e.getSQLState());
//            System.out.println("Error Code: " + e.getErrorCode());
//        } finally {
//            try {
//                if (con != null) con.close();
//
//            } catch (SQLException e) {
//                System.out.println("Error closing connection: " + e.getMessage());
//            }
//        }
//
//
//    }
//}

//
//import java.sql.*;
//class Main {
//    public static void main(String[] args) throws Exception{
//        PreparedStatement pstat = null;
//        String url="jdbc:mysql://localhost:3306/student";
//        String username="root";
//        String password="Dhanush@007";
//
//        try{
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            System.out.println("load drivers.");
//
//            Connection con=DriverManager.getConnection(url,username,password);
//            System.out.println("connected to database.");
//            String query="Insert into emp(id,nam,job_title,salary)values(?,?,?,?);";
//            pstat=con.prepareStatement(query);
//            pstat.setInt(1,6);
//            pstat.setString(2,"sat");
//            pstat.setString(3,"backend");
//            pstat.setDouble(4,900000);
//
//            int rowaffect=pstat.executeUpdate();
//            if(rowaffect>0){
//                System.out.println("inserted  successfully and rows affected are+ "+rowaffect);
//            }
//            else{
//                System.out.println("insert failed");
//            }
//
//
//            ResultSet rs=pstat.executeQuery("Select * from emp");
//            while(rs.next())
//            {
//                System.out.println(rs.getInt("id")+" "+rs.getString("nam")+" "+rs.getString("job_title")+" "+rs.getDouble("salary"));
//            }
//            System.out.println("all rows printed");
//            pstat.close();
//            con.close();
//
//
//
//
//        }
//        catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//        finally{
//            System.out.println("close connection.");
//        }
//
//
//
//    }
//}/
//
//import java.sql.*;
//class Main {
//
//
//    public static void main(String[] args) throws ClassNotFoundException, SQLException {
//        String url="jdbc:mysql://localhost:3306/student";
//        String user="root";
//        String password="Dhanush@007";
//        String query1="UPDATE emp SET nam=?, salary=? WHERE id=?";
//
//        String query2="Select * from emp";
//
//       try {
//           Class.forName("com.mysql.cj.jdbc.Driver");
//       }catch (ClassNotFoundException e) {
//           System.out.println(e.getMessage());
//       }
//       try{
//           Connection con=DriverManager.getConnection(url, user, password);
//           PreparedStatement  st=con.prepareStatement(query1);
//           st.setString(1,"dhanu");
//           st.setDouble(2,800000);
//           st.setInt(3,2);
//
//
//
//           int affectrow=st.executeUpdate();
//          if(affectrow>0){
//              System.out.println("updated to database successfully");
//          }
//          else {
//              System.out.println(" update Failed  to database ");
//          }
//
//          System.out.println("query executed successfully");
//           PreparedStatement st2=con.prepareStatement(query2);
//          ResultSet rs=st2.executeQuery();
//          while(rs.next()){
//              System.out.print(rs.getInt("id")+" "+rs.getString("nam")+" "+rs.getString("job_title")+" "+rs.getString("salary")+" ");
//              System.out.println();
//          }
//          System.out.println();
//          con.close();
//          st.close();
//
//       }
//       catch (SQLException e){
//           System.out.println(e.getMessage());
//
//
//
//       }
//
//       finally
//       {
//           System.out.println("--end--");
//       }
//
//
//    }
//}
//
//
//import java.sql.*;
//
//class Main {
//    public static void main(String[] args) {
//        String url="jdbc:mysql://localhost:3306/student";
//        String user="root";
//        String password="Dhanush@007";
//
//        // Correct UPDATE query
//        String query1="UPDATE emp SET nam=?, salary=? WHERE id=?";
//        String query2="SELECT * FROM emp";
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con=DriverManager.getConnection(url, user, password);
//
//            // PreparedStatement for UPDATE
//            PreparedStatement st=con.prepareStatement(query1);
//            st.setString(1,"ram");     // nam = "ram"
//            st.setDouble(2,900000);    // salary = 900000
//            st.setInt(3,1);            // id = 1 (must exist in table!)
//
//            int affectrow=st.executeUpdate();
//            if(affectrow>0){
//                System.out.println("Updated in database successfully");
//            } else {
//                System.out.println("Update failed (ID not found)");
//            }
//
//            System.out.println("Query executed successfully");
//
//            // Show table
//            PreparedStatement st2=con.prepareStatement(query2);
//            ResultSet rs=st2.executeQuery();
//            while(rs.next()){
//                System.out.print(
//                        rs.getInt("id")+" "+
//                                rs.getString("nam")+" "+
//                                rs.getString("job_title")+" "+
//                                rs.getDouble("salary")
//                );
//                System.out.println();
//            }
//
//            // Close
//            rs.close();
//            st.close();
//            st2.close();
//            con.close();
//
//        } catch (Exception e){
//            System.out.println("Error: " + e.getMessage());
//        } finally {
//            System.out.println("--end--");
//        }
//    }
//}


import java.util.Scanner;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import  java.sql.Connection;
import java.sql.ResultSet;

class Main {
    private static String url="jdbc:mysql://localhost:3306/hostel_db";
    private static String user="root";
    private static String password="yourpassword";

    public static  void main(String[] args) throws ClassNotFoundException,SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        }
        catch (ClassNotFoundException e) {
            System.out.print(e.getMessage());
        }
        try{
            Connection connection=DriverManager.getConnection(url,user,password);

            while(true){
                Scanner scanner=new Scanner(System.in);
                System.out.println("welcome to the hotel : ");
                System.out.println("choice 1 for reservation ");
                System.out.println("choice 2 for view resravations ");
                System.out.println("choice  3 for delete_room resravations ");
                System.out.println("choice  4 for find_person resravations ");
                System.out.println("choice 0 for exit");
                int choice=scanner.nextInt();
                switch (choice) {
                    case 1: reserv_room(connection,scanner);
                    break;

                    case 2: show_list(connection);
                    break;

                    case 3: delete_room(connection,scanner);
                    break;

                    case 4: find_person_room(connection,scanner);
                    break;

                    case 0: exit();
                    scanner.close();
                    return;


                    default:
                        System.out.println("Wrong choice");
                }
            }
        }catch (Exception e)
        {
            System.out.print(e.getMessage());
        }


    }

    private static void reserv_room(Connection connection,Scanner scanner) throws SQLException{

        System.out.print("Enter name : ");
        String name=scanner.next();
        System.out.print("room no : ");
        int room_no=scanner.nextInt();
        System.out.print("Enter contact no : ");
        String contact_no=scanner.next();


        String sql="insert into reservations (guest_name,room_no,contact) values('"+name+"',"+room_no+",'"+contact_no+"')";


        try(Statement statement=connection.createStatement()){
            int count=statement.executeUpdate(sql);
            if(count>0){
                System.out.println("Room has been added successfully");
            }
            else {
                System.out.println("Room has been added failed");
            }

        }catch (SQLException e){
            System.out.print(e.getMessage());

        }



    }
    private static void show_list(Connection connection) throws SQLException {
        String sql = "SELECT * FROM reservations";
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(sql);

            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-5s %-15s %-10s %-15s %-20s%n",
                    "ID", "Name", "Room_No", "Contact", "Time");
            System.out.println("---------------------------------------------------------------");

            while (resultSet.next()) {
                int id = resultSet.getInt("reservation_id");
                String guest_name = resultSet.getString("guest_name");
                int room_no = resultSet.getInt("room_no");
                String contact_no = resultSet.getString("contact");
                String date = resultSet.getTimestamp("rs_date").toString();

                System.out.printf("%-5d %-15s %-10d %-15s %-20s%n",
                        id, guest_name, room_no, contact_no, date);
            }

            System.out.println("---------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void exit() throws SQLException{
        System.out.println("Bye!");

        System.out.print("thank you");
    }

   public static void delete_room(Connection connection,Scanner scanner) throws SQLException{
        System.out.print("Enter room_no : ");
        int room_no=scanner.nextInt();
        String sql="delete from reservations where room_no="+room_no;
        try(Statement statement=connection.createStatement()){
            int count=statement.executeUpdate(sql);
            if(count>0){
                System.out.println("Room has been deleted successfully");
            }
            else {
                System.out.println("Room has been deleted failed");
            }
        }catch (SQLException e){
            System.out.print(e.getMessage());
        }

   }

   public static void find_person_room(Connection connection,Scanner scanner) throws SQLException{
        System.out.println("enter the name:");
        String name=scanner.next();
        System.out.println("enter the phone number :");
        String phone_no=scanner.next();
        String sql="select * from reservations where contact='"+phone_no+"'and guest_name='"+name+"'" ;
        try(Statement statement=connection.createStatement()){
            ResultSet resultSet=statement.executeQuery(sql);
            while(resultSet.next())
            {
                int id=resultSet.getInt("reservation_id");
                String guest_name=resultSet.getString("guest_name");
                int room_no=resultSet.getInt("room_no");
                String contact_no=resultSet.getString("contact");

                String date=resultSet.getTimestamp("rs_date").toString();
                System.out.println(id+" "+guest_name+" "+room_no+" "+contact_no+" "+date);

            }

        }
        catch (SQLException e){
            System.out.print(e.getMessage());
        }
   }



}
