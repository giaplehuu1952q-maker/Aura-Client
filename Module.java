package vn.auraclient;

public final class Module {
    public enum Category {
        RENDER, MISC, DONUT, MACRO, MOVEMENT, COMBAT, ANUBIS_CLIENT, BASE_FINDING, VISUALS
    }
    public final String name;
    public final String description;
    public final Category category;
    public boolean enabled;

    public Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }
}
