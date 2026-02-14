public class Ticket {
    public int id;
    public int setor_id;
    public StatusTicket status;
    private LocalDate createdat;
    private Optional<LocalDate> updated_at;

    public Ticket(int id, int setor_id, StatusTicket status) {
        this.id = id;
        this.setor_id = setor_id;
        this.status = status;
        this.createdat = LocalDate.now();
        this.updated_at = Optional.empty();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSetor_id() {
        return setor_id;
    }

    public void setSetor_id(int setor_id) {
        this.setor_id = setor_id;
    }

    public StatusTicket getStatus() {
        return status;
    }

    public void setStatus(StatusTicket status) {
        this.status = status;
        this.updated_at = Optional.of(LocalDate.now());
    }

    public LocalDate getCreatedat() {
        return createdat;
    }

    public Optional<LocalDate> getUpdated_at() {
        return updated_at;
    }
}
