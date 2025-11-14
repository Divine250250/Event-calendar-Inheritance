import java.time.LocalDateTime;

public class Sports extends Event{
    private String type;
    private String team1;
    private String team2;

    public Sports(String name, String location, LocalDateTime time, int duration, String type, String team1, String team2){
        super(name, location,time,duration);
        this.type = type;
        this.team1 = team1;
        this.team2 = team2;
    }
    //Getters
    public String getType() {
        return type;
    }
    public String getTeam1() {
        return team1;
    }
    public String getTeam2() {
        return team2;
    }
    //Setters
    public void setType(String type) {
        this.type = type;
    }
    public void setTeam1(String team1) {
        this.team1 = team1;
    }
    public void setTeam2(String team2) {
        this.team2 = team2;
    }
    @Override
    public String toString() {
        return super.toString() + "\nSport Type: " + type + "\nTeam 1: " + team1
                + "\nTeam 2: " + team2;
    }
}
