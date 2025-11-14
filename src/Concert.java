import java.time.LocalDateTime;

public class Concert extends Event{
    private String performer;
    private String booking;
    //Methods
    public Concert(String name, String location, LocalDateTime time, int duration, String performer, String booking) {
        super(name, location,  time, duration);
        this.performer = performer;
        this.booking = booking;
    }
    public String getPerformer(){
        return performer;
    }
    public String getBooking(){
        return booking;
    }
    //setters
    public void setPerformer(String performer){
        this.performer = performer;
    }
    public void setBooking(String booking){
        this.booking = booking;
    }
    @Override
    public String toString() {
        return super.toString() + "\nPerformer: " + performer + "\nBooking Agency: " + booking + "\n";
    }
}
