package API;

import java.util.List;

public class Pet {
    private Long id;
    private Categoryes category;
    private String name;
    private List<String> photoUrls;
    private List<Tag> tags;
    private String status;


    public Pet() {
    }

    public Pet(Long id, Categoryes category, String name, List<String> photoUrls, List<Tag> tags, String status) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.photoUrls = photoUrls;
        this.tags = tags;
        this.status = status;
    }

    // Геттеры
    public Long getId() { return id; }

    public Categoryes getCategory() { return category; }

    public String getName() { return name; }

    public List<String> getPhotoUrls() { return photoUrls; }

    public List<Tag> getTags() { return tags; }

    public String getStatus() { return status; }

    // Сеттеры
    public void setId(Long id) { this.id = id; }

    public void setCategory(Categoryes category) { this.category = category; }

    public void setName(String name) { this.name = name; }

    public void setPhotoUrls(List<String> photoUrls) { this.photoUrls = photoUrls; }

    public void setTags(List<Tag> tags) { this.tags = tags; }

    public void setStatus(String status) { this.status = status; }
}

class Category {
    private Long id;
    private String name;


    public Category() {
    }

    public Category(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }
}

class Tag {
    private Long id;
    private String name;


    public Tag() {
    }

    public Tag(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }
}
