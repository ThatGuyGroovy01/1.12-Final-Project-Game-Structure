public class Room {
    private final String name;
    private final String description;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void describe() {
        System.out.println(name + " - " + description);
    }
}
