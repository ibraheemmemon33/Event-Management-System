import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EventManager manager = new EventManager();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addEvent();
                    break;
                case 2:
                    viewAllEvents();
                    break;
                case 3:
                    searchEvent();
                    break;
                case 4:
                    deleteEvent();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 5.");
            }
        }

        System.out.println("Thank you for using the Event Management System. Goodbye!");
    }


    private static void printMenu() {
        System.out.println();
        System.out.println("===== EVENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Event");
        System.out.println("2. View All Events");
        System.out.println("3. Search Event by ID");
        System.out.println("4. Delete Event by ID");
        System.out.println("5. Exit");
    }

    private static void addEvent() {
        int id = readInt("Enter event ID: ");
        String name = readText("Enter event name: ");
        String date = readText("Enter event date (e.g. 25-12-2026): ");
        String venue = readText("Enter event venue: ");

        Event event = new Event(id, name, date, venue);

        if (manager.addEvent(event)) {
            System.out.println("Event added successfully.");
        } else {
            System.out.println("An event with ID " + id + " already exists.");
        }
    }

    private static void viewAllEvents() {
        if (manager.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        ArrayList<Event> events = manager.getAllEvents();
        System.out.println("--- All Events (" + events.size() + ") ---");
        for (Event event : events) {
            System.out.println(event);
        }
    }

    private static void searchEvent() {
        if (manager.isEmpty()) {
            System.out.println("No events available to search.");
            return;
        }

        int id = readInt("Enter event ID to search: ");
        Event event = manager.findById(id);

        if (event != null) {
            System.out.println("Event found:");
            System.out.println(event);
        } else {
            System.out.println("No event found with ID " + id + ".");
        }
    }

    private static void deleteEvent() {
        if (manager.isEmpty()) {
            System.out.println("No events available to delete.");
            return;
        }

        int id = readInt("Enter event ID to delete: ");

        if (manager.deleteById(id)) {
            System.out.println("Event deleted successfully.");
        } else {
            System.out.println("No event found with ID " + id + ".");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }


    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}

class EventManager {

    private final ArrayList<Event> events = new ArrayList<>();


    public boolean addEvent(Event event) {
        if (findById(event.getId()) != null) {
            return false;
        }
        events.add(event);
        return true;
    }


    public ArrayList<Event> getAllEvents() {
        return new ArrayList<>(events);
    }


    public Event findById(int id) {
        for (Event event : events) {
            if (event.getId() == id) {
                return event;
            }
        }
        return null;
    }

     
    public boolean deleteById(int id) {
        Event event = findById(id);
        if (event == null) {
            return false;
        }
        events.remove(event);
        return true;
    }

    public boolean isEmpty() {
        return events.isEmpty();
    }
}

class Event {

    private final int id;
    private final String name;
    private final String date;
    private final String venue;

    public Event(int id, String name, String date, String venue) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.venue = venue;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getVenue() {
        return venue;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Date: %s | Venue: %s",
                id, name, date, venue);
    }
}