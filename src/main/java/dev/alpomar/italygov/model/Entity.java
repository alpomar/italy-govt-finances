package dev.alpomar.italygov.model;

public class Entity {

    private final String code;
    private final String name;
    private final String type;

    public Entity(String code, String name, String type) {
        this.code = code;
        this.name = name;
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}
