import java.time.LocalDateTime;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {

        ArrayList<Event> events = new ArrayList<>();

        // Guest speaker
        events.add(new GuestSpeaker(
                "Research Festival: Exploring New Horizons", "The hive, Ashesi University",
                LocalDateTime.of(2025, 11, 10, 9, 0), 120,
                "Dr. Patrick Awuah", "Panel discussion on innovation in Africa"));

        events.add(new GuestSpeaker("The Integrity Talk", "RB 100, Ashesi University",
                LocalDateTime.of(2025, 11, 6, 16, 30), 90,
                "Not communicated", "Join us for an inspiring conversation on the practicality of ethics in the working world —" +
                " and explore how ethical decision-making shapes careers, drives meaningful change, and ensures that “doing good” " +
                "truly creates lasting impact. The Integrity Talk series features Carl Manlan, an economist, development practitioner," +
                " and Vice President of Social Impact for VISA Central and Eastern Europe, Middle East, and Africa."));

        //Sports
        events.add(new Sports("Ashesi Eagles vs Legon Lions Friendly Match", "Stadium Field, Ashesi University",
                LocalDateTime.of(2025, 11, 22, 16, 0), 90, "Football",
                "Ashesi Eagles", "Legon Lions"));

        events.add(new Sports("Interclass-Ashesi Basketball Tournament Finals", "Basketball court, Ashesi University",
                LocalDateTime.of(2025, 11, 23, 15, 0),
                60, "Basketball", "2028", "2016"));

        //Concert
        events.add(new Concert("Ashesi Homecoming Concert: Sound of Africa", "Archer Cornfield Courtyard",
                LocalDateTime.of(2025, 11, 29, 19, 0), 180, "Ashesi choir", "N/A"));

        events.add(new Concert("ASC Campus Night", "basketball court", LocalDateTime.of(2025, 12, 1, 20, 0),
                360, "All students", "N/A"));

        //Party
        events.add(new Party("UBORA", "Combos and Casa, East Legon Hills, Accra", LocalDateTime.of(2025, 11,
                30, 20, 0), 240, "Student Council", "Not stated", "Classy", "Classy"));

        events.add(new Party("Christmas Celebration", "Archer Cornfield  Courtyard, Ashesi University", LocalDateTime.of(2025,
                12, 5, 15, 0), 180, "Ashesi university", "N/A", "Winter Wonderland",
                "N/A"));

        //Recruitment
        events.add(new Recruitment("Career fair 2026", "Ashesi University", LocalDateTime.of(2026, 3, 3,
                10, 0), 180, "N/A", "All kinds", "Depends", "N/A"));

        events.add(new Recruitment("Finance & Consulting Career Fair", "Conference Hall B", LocalDateTime.of(2025,
                12, 4, 11, 0), 120, "Global Finance Ltd.", "Finance Analyst",
                "Degree in Finance/Economics/Business administration", "N/A"));

        //Displaying all events
        for (Event e : events) {
            System.out.println(e);
            System.out.println();
        }
    }
}
