package ticket.booking.entities;

public class Train {

    private String trainId;

    private int trainNo;

    private String trainName;

    private String fromStation;

    private String toStation;

    private String departureTime;

    public Train() {
    }

    public Train(String trainId,
                 int trainNo,
                 String trainName,
                 String fromStation,
                 String toStation,
                 String departureTime) {

        this.trainId = trainId;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.departureTime = departureTime;
    }

    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public int getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(int trainNo) {
        this.trainNo = trainNo;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getFromStation() {
        return fromStation;
    }

    public void setFromStation(String fromStation) {
        this.fromStation = fromStation;
    }

    public String getToStation() {
        return toStation;
    }

    public void setToStation(String toStation) {
        this.toStation = toStation;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getTrainInfo() {

        return String.format(
                "Train ID: %s | Train No: %d | Train Name: %s | From: %s | To: %s | Departure: %s",
                trainId,
                trainNo,
                trainName,
                fromStation,
                toStation,
                departureTime
        );
    }
}