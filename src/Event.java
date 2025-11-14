import java.time.LocalDateTime;
public class Event {
    //Data fields
    private String name;
    private String location;
    private LocalDateTime time;
    private int duration;

    //Methods
    // constructor
    public Event(){

    }
    public Event(String name, String location, LocalDateTime time, int duration) {
        this.name = name;
        this.location = location;
        this.time = time;
        this.duration = duration;
    }
    //Getters
    public  String getName() {
        return name;
    }
    public String getLocation() {
        return location;
    }
    public LocalDateTime getTime() {
        return time;
    }
    public int getDuration() {
        return duration;
    }
    //Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setTime(LocalDateTime time){
        this.time = time;
    }
    public void setDuration(int duration){
        this.duration = duration;
    }

    //A method for user to enter date and time
    public void setDateTime(int year, int month, int day, int hour, int minute) {
        this.time = LocalDateTime.of(year, month, day, hour, minute);
    }

    //toString method
    public String toString(){
    String info;
    info = "              Event Information:\nName: "+name+"\nLocation: "+location+ "\nDate&Time: " + time +
            "\nDuration: " + duration + " minutes\n";
    return info;
    }
}
