import java.time.LocalDateTime;

public class GuestSpeaker extends Event{
    //Data fields
    private String speaker;
    private String summary;

    //Methods
    //Constructor
    public GuestSpeaker(String name, String location, LocalDateTime time, int duration, String speaker, String summary) {
        super(name, location, time, duration);
        this.speaker = speaker;
        this.summary = summary;
    }
    //Getters
    public String getSpeaker(){
        return speaker;
    }
    public String getSummary(){
        return summary;
    }
    //Setters
    public void setSpeaker(String speaker){
        this.speaker=speaker;
    }
    public void setSummary(String summary){
        this.summary=summary;
    }
    @Override
    public String toString() {
        return super.toString()+"\nSpeaker: " + speaker + "\nSummary: " + summary;
    }
}
