package itsd.spring1.Entity;

import jakarta.persistence.*;

@Entity
public class MenuCategory {

    @Id @Column(name = "MenuCategoryID", length = 3) String id;

    @Column(length = 32) String description;

    public MenuCategory() {}
    public MenuCategory(String id, String description) {
        this.id = id;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "categoryID=" + id + ", desc=" + description;
    }
}
