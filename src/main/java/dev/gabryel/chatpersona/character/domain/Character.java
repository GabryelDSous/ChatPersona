package dev.gabryel.chatpersona.character.domain;

import java.util.UUID;

public class Character {
    private UUID id;
    private UUID creatorId;
    private String name;
    private String tagline;
    private String description;
    private String greeting;
    private String imageKey;

    public Character(UUID id, UUID creatorId, String name, String tagline, String description, String greeting, String imageKey) {
        this.id = id;
        this.creatorId = creatorId;
        changeName(name);
        changeTagline(tagline);
        changeDescription(description);
        changeGreeting(greeting);
        changeImageKey(imageKey);
    }

    public void changeImageKey(String newImageKey) {
        this.imageKey = newImageKey;
    }

    public void changeName(String newName) {
        if (newName == null || newName.isBlank())
            throw new IllegalArgumentException("Name too short");
        this.name = newName;
    }

    public void changeTagline(String newTagline) {
        if (newTagline == null || newTagline.isBlank() || newTagline.length() < 5)
            throw new IllegalArgumentException("Tagline too short");
        this.tagline = newTagline;
    }

    public void changeDescription(String newDescription) {
        if (newDescription == null || newDescription.isBlank() || newDescription.length() < 10)
            throw new IllegalArgumentException("Description too short");
        this.description = newDescription;
    }

    public void changeGreeting(String newGreeting) {
        if (newGreeting == null || newGreeting.isBlank())
            throw new IllegalArgumentException("Greeting too short");
        this.greeting = newGreeting;
    }

    public UUID getId() {
        return id;
    }

    public UUID getCreatorId() {
        return creatorId;
    }

    public String getName() {
        return name;
    }

    public String getTagline() {
        return tagline;
    }

    public String getDescription() {
        return description;
    }

    public String getGreeting() {
        return greeting;
    }

    public String getImageKey() {
        return imageKey;
    }
}
