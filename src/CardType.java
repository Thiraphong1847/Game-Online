public enum CardType {
    MONSTER("มอนสเตอร์"),
    HEALING("รักษา"),
    EXIT("ทางออก"),
    EMPTY("ว่าง");

    private final String name;
    CardType(String name) { this.name = name; }
    public String getName() { return name; }
}
