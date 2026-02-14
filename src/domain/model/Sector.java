public class Sector {
    public int id;
    public int event_id;
    public String name;
    public int total_capacity;
    public double price;

    public Sector(int id, int event_id, String name, int total_capacity, double price) {
        this.id = id;
        this.event_id = event_id;
        this.name = name;
        this.total_capacity = total_capacity;
        this.price = price;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getEvent_id() {
        return event_id;
    }
    public void setEvent_id(int event_id) {
        this.event_id = event_id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getTotal_capacity() {
        return total_capacity;
    }
    public void setTotal_capacity(int total_capacity) {
        this.total_capacity = total_capacity;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}
