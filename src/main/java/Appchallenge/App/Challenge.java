package Appchallenge.App;

public class Challenge {
    private Long id;
    private String description;
    private String month;

    public String getMonth() {
        return month;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Challenge(Long id, String month, String description) {
        this.id=id;
        this.month=month;
        this.description=description;
    }
}
