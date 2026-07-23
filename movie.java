import java.sql.*;
import java.util.Scanner;
public class movie {
    static final String URL = "jdbc:mysql://localhost:3306/theatre";
    static final String USER = "root";
    static final String PASSWORD = "test@123";   
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            try ( // Establish Connection
                    Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
                int choice;
                do {
                    
                    System.out.println("\n========== MOVIE TICKET ==========");
                    System.out.println("1. Book Ticket");
                    System.out.println("2. View Ticket");
                    System.out.println("3. Update Ticket Details");
                    System.out.println("4. Cancel Ticket");
                    
                    System.out.println("5. Exit");
                    System.out.print("Enter your choice: ");
                    choice = sc.nextInt();
                    switch(choice) {
                        case 1:
                            System.out.print("Enter Booking Id: ");
                            int Booking_Id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Movie Name: ");
                            String Movie_Name = sc.nextLine();
                            System.out.print("Enter The Seat Number");
                            int Seat_No=sc.nextInt();
                            System.out.print("Enter Price: ");
                            int Price = sc.nextInt();
                            System.out.print("Enter Show Timing: ");
                            String Show_Timing = sc.next();
                            String insert = "INSERT INTO ticket VALUES(?,?,?,?,?)";
                            PreparedStatement ps = con.prepareStatement(insert);
                    {
                        ;
                        
                        ps.setInt(1, Booking_Id);
                    }
                            ps.setString(2, Movie_Name);
                            ps.setInt(3, Seat_No);
                            ps.setInt(4, Price);
                            ps.setString(5, Show_Timing);
                            
                            int row = ps.executeUpdate();
                            if(row > 0)
                                System.out.println("Your Ticket Has Been Booked Successfully.");
                            break;
                        case 2:
                            Statement st = con.createStatement();
                            ResultSet rs = st.executeQuery("SELECT * FROM Ticket");
                            System.out.println("\n--------------------------------------------");
                            System.out.println("Booking_Id\tMovie_Name\tSeat_No\tPrice\tShow_Timing");
                            System.out.println("--------------------------------------------");
                            while(rs.next()) {
                                System.out.println(
                                        rs.getInt("Booking_Id") + "\t" +
                                                rs.getString("Movie_Name") + "\t" +
                                                rs.getInt("Seat_No") + "\t" +
                                                rs.getInt("Price") + "\t\t" +
                                                rs.getString("Show_Timing"));
                            }
                            break;
                        case 3:
                            System.out.print("Enter Booking ID: ");
                            int Book = sc.nextInt();
                            
                                   
                            System.out.print("Enter New Seat No: ");
                            int New_Seat_No = sc.nextInt();
                            String update = "UPDATE ticket SET Seat_No=? WHERE Booking_Id=?";
                            PreparedStatement ps2 = con.prepareStatement(update);
                           
                            ps2.setInt(1, New_Seat_No);
                            ps2.setInt(2,Book);
                            int updateRow = ps2.executeUpdate();
                            if(updateRow > 0)
                                System.out.println(" Seat Number are Updated Successfully.");
                            else
                                System.out.println("Booking Id  Not Found");
                            break;
                        case 4:
                            System.out.print("Enter Booking_Id: ");
                            int did = sc.nextInt();
                            String delete = "DELETE FROM ticket WHERE Booking_Id=?";
                            PreparedStatement ps3 = con.prepareStatement(delete);
                            ps3.setInt(1, did);
                            int deleteRow = ps3.executeUpdate();
                            if(deleteRow > 0)
                                System.out.println("Your Ticket Has Been Cancelled Successfully.");
                            else
                                System.out.println("Booking Id Not Found.");
                            break;
                        

                        case 6 :
                            System.out.println("Thank You...");
                            break;
                        default:
                            System.out.println("Invalid Choice.");
                    }
                } while(choice != 5);
            }
            sc.close();
        }
        catch(ClassNotFoundException e) {
            System.out.println("MySQL Driver Not Found.");
        }
        catch(SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}

