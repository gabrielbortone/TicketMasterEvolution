public class Event {
    private int id;
    private String name;
    private String description;
    private String date;
    private String location;

    public Event(String name, String date, String description, String location) {
        this.name = name;
        this.date = date;
        this.description = description;
        this.location = location;
    }

    public Event(int id, String name, String date, String description, String location) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.description = description;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }
}
