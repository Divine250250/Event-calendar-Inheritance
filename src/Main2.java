//This main class is for my testing how it works when the data is entered by the user
import java.time.LocalDateTime;
import java.util.*;
public class Main2 {
    public static void main(String[] args){
        String name;
        String location;
        String choice;
        String sport;
        ArrayList<Event> events = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        Event obj = null;

        while(true) {
            System.out.print("Enter name of the event: ");
            name = input.nextLine();
            System.out.print("Enter location of the event: ");
            location = input.nextLine();
            System.out.print("Enter year: ");
            int year = input.nextInt();
            System.out.print("Enter month: ");
            int month = input.nextInt();
            System.out.print("Enter day: ");
            int day = input.nextInt();
            System.out.print("Enter hour (24h): ");
            int hour = input.nextInt();
            System.out.print("Enter minute: ");
            int minute = input.nextInt();
            System.out.print("Enter duration in minutes: ");
            int duration = input.nextInt();
            input.nextLine();
            LocalDateTime time = LocalDateTime.of(year, month, day, hour, minute);
            System.out.print("Choose type of event (Guest Speaker, Sports, Concert, Party, Recruitment): ");
            choice = input.nextLine().toLowerCase().trim().replace(" ", "");
            EventType type = EventType.valueOf(choice.toUpperCase());

            if (type == EventType.GUESTSPEAKER) {
                String speaker;
                System.out.print("Enter name of the speaker: ");
                speaker = input.nextLine().toLowerCase().trim();
                System.out.print("Enter summary of the talk: ");
                String summary = input.nextLine();
                obj = new GuestSpeaker(name, location, time, duration, speaker, summary);
            } else if (type == EventType.SPORTS) {
                System.out.print("Choose type of Sport ( Football, Volleyball, Tennis, etc): ");
                sport = input.nextLine();
                String team1;
                String team2;
                System.out.print("Enter name of team 1: ");
                team1 = input.nextLine().toLowerCase().trim();
                System.out.print("Enter name of team 2: ");
                team2 = input.nextLine().toLowerCase().trim();
                obj = new Sports(name, location, time, duration, sport, team1, team2);
            } else if (type == EventType.CONCERT) {
                String performer;
                String booking;
                System.out.print("Enter name of performer: ");
                performer = input.nextLine();
                System.out.print("Enter the booking link: ");
                booking = input.nextLine();
                obj = new Concert(name, location, time, duration, performer, booking);
            } else if (type == EventType.PARTY) {
                String host;
                String dj;
                String theme;
                String dressCode;
                System.out.print("Enter name of the host: ");
                host = input.nextLine();
                System.out.print("Enter names of Djs: ");
                dj = input.nextLine();
                System.out.print("Enter the theme of the party: ");
                theme = input.nextLine();
                System.out.print("Enter the dress code of the party: ");
                dressCode = input.nextLine();
                obj = new Party(name, location, time, duration, host, dj, theme, dressCode);
            } else if (type == EventType.RECRUITMENT) {
                String company;
                String position;
                String requirements;
                String description;
                System.out.print("Enter name of the company: ");
                company = input.nextLine();
                System.out.print("Enter position available: ");
                position = input.nextLine();
                System.out.print("Enter requirements: ");
                requirements = input.nextLine();
                System.out.print("Enter description: ");
                description = input.nextLine();
                obj = new Recruitment(name, location, time, duration, company, position, requirements, description);
            } else {
                System.out.println("Invalid Type of Event");
            }
            events.add(obj);
            System.out.print("Do you want to add another event? (1.yes, 2.no): ");
            int a = input.nextInt();
            if (a == 2) {
                break;
            }
        }
        System.out.println("Current Events Entered:");
        for (Event i : events) {
            System.out.println(i);
        }
    }
}