import java.time.LocalDate;

public class Order {
    private int id;
    private int user_id;
    private double total_price;
    private OrderStatus status;
    private LocalDate createdat;
    private Optional<LocalDate> updated_at;

    public Order(int id, int user_id, double total_price, OrderStatus status, int quantity) {
        this.id = id;
        this.user_id = user_id;
        this.total_price = total_price;
        this.status = status;
        this.created_at = LocalDate.now();
        this.updated_at = Optional.empty();
    }

    public Order(int user_id, int total_price, OrderStatus status, int quantity) {
        this.id = id;
        this.user_id = user_id;
        this.total_price = total_price;
        this.status = status;
        this.created_at = LocalDate.now();
        this.updated_at = Optional.empty();
    }

    public void Update(String user_id, double total_price, OrderStatus status) {
        this.user_id = user_id;
        this.total_price = total_price;
        this.status = status;
        this.updated_at = Optional.of(LocalDate.now());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(double total_price) {
        this.total_price = total_price;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDate getCreatedat() {
        return createdat;
    }

    public Optional<LocalDate> getUpdated_at() {
        return updated_at;
    }
}
