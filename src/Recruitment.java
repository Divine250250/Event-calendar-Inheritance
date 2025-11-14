import java.time.LocalDateTime;

public class Recruitment extends Event{
    private String company;
    private String position;
    private String requirements;
    private String description;

    //Methods
    Recruitment(String name, String location, LocalDateTime time, int duration, String company, String position, String requirements, String description){
        super(name, location,  time, duration);
        this.company = company;
        this.position = position;
        this.requirements = requirements;
        this.description = description;
    }
    //Getters
    public String getCompany(){
        return company;
    }
    public String getPosition(){
        return position;
    }
    public String getRequirements(){
        return requirements;
    }
    public String getDescription(){
        return description;
    }
    //Setters
    public void setCompany(String company){
        this.company = company;
    }
    public void setPosition(String position){
        this.position = position;
    }
    public void setRequirements(String requirements){
        this.requirements = requirements;
    }
    public void setDescription(String description){
        this.description = description;
    }
    @Override
    public String toString() {
        return super.toString() + "Company: " + company + "\nPosition: " + position +
                "\nDescription: " + description + "\nRequirements: " + requirements;
    }
}
