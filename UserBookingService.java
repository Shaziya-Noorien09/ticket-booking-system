package ticket.booking.Services;
import ticket.booking.db.DatabaseManager;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserBookingService {

    private User user;

    public UserBookingService(User user) {
        this.user = user;
    }

    public UserBookingService() {
    }

    // SIGNUP
    public Boolean signUp(User user1) {

        String checkQuery =
                "SELECT * FROM users WHERE name = ?";

        String insertQuery =
                "INSERT INTO users(user_id, name, password, hashed_password) VALUES(?,?,?,?)";

        try {

            Connection connection =
                    DatabaseManager.getConnection();

            // CHECK EXISTING USER
            PreparedStatement checkPs =
                    connection.prepareStatement(checkQuery);

            checkPs.setString(1,
                    user1.getName());

            ResultSet rs =
                    checkPs.executeQuery();

            if(rs.next()) {

                System.out.println("Username already exists");

                return Boolean.FALSE;
            }

            // INSERT NEW USER
            PreparedStatement insertPs = connection.prepareStatement(insertQuery);

            insertPs.setString(1, user1.getUserId());

            insertPs.setString(2, user1.getName());

            insertPs.setString(3, user1.getPassword());

            insertPs.setString(4, user1.getHashedPassword());

            int rowsInserted = insertPs.executeUpdate();

            return rowsInserted > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return Boolean.FALSE;
        }
    }

    // LOGIN
    public Boolean loginUser() {

        String query = "SELECT * FROM users WHERE name = ?";

        try {

            Connection connection = DatabaseManager.getConnection();

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, user.getName());

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                String dbPassword = rs.getString("password");

                // IMPORTANT FIX
                user.setUserId(rs.getString("user_id"));

                return dbPassword.equals(user.getPassword());
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return Boolean.FALSE;
    }

    // FETCH BOOKINGS
    public void fetchBookings() {

        String query = "SELECT * FROM bookings WHERE user_id = ?";

        try {

            Connection connection = DatabaseManager.getConnection();

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, user.getUserId());

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println("Ticket ID: " + rs.getString("ticket_id"));

                System.out.println("Train ID: " + rs.getString("train_id"));

                System.out.println("Source: " + rs.getString("source"));

                System.out.println("Destination: " + rs.getString("destination"));

                System.out.println(
                        "Travel Date: "
                                + rs.getString("travel_date"));

                System.out.println(
                        "Seat Number: "
                                + rs.getInt("seat_no"));

                System.out.println("----------------------");
            }

            if(!found) {

                System.out.println("No tickets booked yet.");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    public List<Train> getTrains(
            String source,
            String destination) {

        try {

            TrainService trainService = new TrainService();

            return trainService.searchTrains(source, destination);

        } catch (Exception e) {

            e.printStackTrace();

            return new ArrayList<>();
        }
    }
    public Boolean bookTicket(
            User user,
            String trainId,
            String source,
            String destination,
            String travelDate,
            int seatNo) {

        String query =
                "INSERT INTO bookings(ticket_id, user_id, train_id, source, destination, travel_date, seat_no) VALUES(?,?,?,?,?,?,?)";

        try {

            Connection connection =
                    DatabaseManager.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, UUID.randomUUID().toString());

            ps.setString(2, user.getUserId());

            ps.setString(3, trainId);

            ps.setString(4, source);

            ps.setString(5, destination);

            ps.setString(6, travelDate);

            ps.setInt(7, seatNo);

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return Boolean.FALSE;
        }
    }
}


