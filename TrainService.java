package ticket.booking.Services;

import ticket.booking.db.DatabaseManager;
import ticket.booking.entities.Train;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TrainService {

    // SEARCH TRAINS
    public List<Train> searchTrains(
            String source,
            String destination) {

        List<Train> trains =
                new ArrayList<>();

        String query =
                "SELECT * FROM trains WHERE from_station = ? AND to_station = ?";

        try {

            Connection connection =
                    DatabaseManager.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, source);

            ps.setString(2, destination);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Train train =
                        new Train();

                train.setTrainId(
                        rs.getString("train_id"));

                train.setTrainNo(
                        rs.getInt("train_no"));

                train.setTrainName(
                        rs.getString("train_name"));

                train.setFromStation(
                        rs.getString("from_station"));

                train.setToStation(
                        rs.getString("to_station"));

                train.setDepartureTime(
                        rs.getString("departure_time"));

                trains.add(train);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return trains;
    }
}