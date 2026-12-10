package dev.gabryel.chatpersona.character.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "tb_characters")
public class CharacterEntity {
    @Id
    private UUID id;

    @Column(name = "creator_id", nullable = false)
    private UUID creatorId;

    @Column(name = "name", length = 120, nullable = false)
    private String name;

    @Column(name = "tagline", length = 100, nullable = false)
    private String tagline;

    @Column(name = "description", length = 1500, nullable = false)
    private String description;

    @Column(name = "greeting", length = 4000, nullable = false)
    private String greeting;

    @Column(name = "image_key")
    private String imageKey;

    public CharacterEntity() {
    }

    public CharacterEntity(UUID id, UUID creatorId, String name, String tagline, String description, String greeting, String imageKey) {
        this.id = id;
        this.creatorId = creatorId;
        this.name = name;
        this.tagline = tagline;
        this.description = description;
        this.greeting = greeting;
        this.imageKey = imageKey;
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
