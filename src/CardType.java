
// กำหนดประเภทของการ์ด

public enum CardType {
    TRAP("กับดัก", "⚠️"),
    MONSTER("มอนสเตอร์", "👹"),
    HEALING("รักษา", "💚"),
    EXIT("ทางออก", "🚪");

    private final String name;
    private final String icon;

    CardType(String name, String icon) {
        this.name = name;
        this.icon = icon;
    }

    public String getName() { return name; }
    public String getIcon() { return icon; }
}