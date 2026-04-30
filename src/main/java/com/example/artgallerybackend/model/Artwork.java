package com.example.artgallerybackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

@Entity
@Table(name = "artworks")
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    private BigDecimal price;

    @Lob
    private byte[] image;

    private String imageType;

    private String category;

    private String frameType;

    private String medium;

    private String dimensions;

    private String status;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private User artist;

    // Constructors
    public Artwork() {}

    public Artwork(String title, String description, BigDecimal price, byte[] image, String imageType, String category, String frameType, String medium, String dimensions, String status, User artist) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.image = image;
        this.imageType = imageType;
        this.category = category;
        this.frameType = frameType;
        this.medium = medium;
        this.dimensions = dimensions;
        this.status = status;
        this.artist = artist;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public byte[] getImage() { return image; }
    public void setImage(byte[] image) { this.image = image; }

    public String getImageType() { return imageType; }
    public void setImageType(String imageType) { this.imageType = imageType; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getFrameType() { return frameType; }
    public void setFrameType(String frameType) { this.frameType = frameType; }

    public String getMedium() { return medium; }
    public void setMedium(String medium) { this.medium = medium; }

    public String getDimensions() { return dimensions; }
    public void setDimensions(String dimensions) { this.dimensions = dimensions; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getArtist() { return artist; }
    public void setArtist(User artist) { this.artist = artist; }
}