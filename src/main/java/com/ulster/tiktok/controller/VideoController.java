package com.ulster.tiktok.controller;

import com.ulster.tiktok.model.VideoMetadata;
import com.ulster.tiktok.service.VideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/videos")
@CrossOrigin(origins = "*")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping
    public ResponseEntity<List<VideoMetadata>> getFeed() {
        return ResponseEntity.ok(videoService.getAllVideos());
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadVideo(
            @RequestParam("title") String title,
            @RequestParam("creator") String creator,
            @RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Video file is required"));
        }
        try {
            VideoMetadata saved = videoService.uploadNewVideo(title, creator, file);
            return ResponseEntity.ok(saved);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<VideoMetadata> likeVideo(@PathVariable String id) {
        return ResponseEntity.ok(videoService.likeVideo(id));
    }
}
