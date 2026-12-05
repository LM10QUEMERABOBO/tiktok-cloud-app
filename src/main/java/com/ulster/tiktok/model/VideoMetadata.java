package com.ulster.tiktok.model;

import com.azure.spring.data.cosmos.core.mapping.Container;
import com.azure.spring.data.cosmos.core.mapping.PartitionKey;
import org.springframework.data.annotation.Id;
import java.time.Instant;
import java.util.UUID;

@Container(containerName = "videos")
public class VideoMetadata {

    @Id
    private String id;

    @PartitionKey
    private String category;

    private String title;
    private String creator;
    private String videoUrl;
    private int likes;
    private String createdAt;

    public VideoMetadata() {
        this.id = UUID.randomUUID().toString();
        this.category = "general";
        this.likes = 0;
        this.createdAt = Instant.now().toString();
    }

    public VideoMetadata(String title, String creator, String videoUrl) {
        this();
        this.title = title;
        this.creator = creator;
        this.videoUrl = videoUrl;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCreator() { return creator; }
    public void setCreator(String creator) { this.creator = creator; }
    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    public int getLikes() { return likes; }
    public void setLikes(int likes) { this.likes = likes; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
