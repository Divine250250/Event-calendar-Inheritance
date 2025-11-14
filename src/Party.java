import java.time.LocalDateTime;

public class Party extends Event{
    private String host;
    private String dj;
    private String theme;
    private String dressCode;

    public Party(String name, String location, LocalDateTime time, int duration, String host, String dj, String theme, String dressCode) {
        super(name, location, time, duration);
        this.host = host;
        this.dj = dj;
        this.theme = theme;
        this.dressCode = dressCode;
    }
    //Getters
    public String getHost(){
        return host;
    }
    public String getDj(){
        return dj;
    }
    public String getTheme(){
        return theme;
    }
    public String getDressCode(){
        return dressCode;
    }
    //Setters
    public void setHost(String host){
        this.host = host;
    }
    public void setDj(String dj){
        this.dj = dj;
    }
    public void setTheme(String theme){
        this.theme = theme;
    }
    public void setDressCode(String dressCode){
        this.dressCode = dressCode;
    }
    @Override
    public String toString() {
        return super.toString() + "\nHost: " + host + "\nDJ: " + dj
                + "\nTheme: " + theme + "\nDress Code: " + dressCode + "\n";
    }
}
