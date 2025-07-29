package mission.model;

public class Cuisine {
    private int id;
    private String name;

    public Cuisine(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
