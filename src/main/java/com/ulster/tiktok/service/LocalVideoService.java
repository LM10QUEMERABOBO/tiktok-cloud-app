package com.ulster.tiktok.service;

import com.ulster.tiktok.model.VideoMetadata;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@Primary
@Profile("local")
public class LocalVideoService extends VideoService {

    private final List<VideoMetadata> localFeed = new CopyOnWriteArrayList<>();
    private final Path uploadDir = Paths.get("uploads");

    public LocalVideoService() throws IOException {
        super(null, null);
        Files.createDirectories(uploadDir);
    }

    @Override
    public List<VideoMetadata> getAllVideos() {
        List<VideoMetadata> copy = new ArrayList<>(localFeed);
        copy.sort(Comparator.comparing(VideoMetadata::getCreatedAt).reversed());
        return copy;
    }

    @Override
    public VideoMetadata uploadNewVideo(String title, String creator, MultipartFile file) throws IOException {
        String filename = UUID.randomUUID() + "-" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), uploadDir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
        VideoMetadata meta = new VideoMetadata(title, creator, "/uploads/" + filename);
        localFeed.add(meta);
        return meta;
    }

    @Override
    public VideoMetadata likeVideo(String id) {
        VideoMetadata video = localFeed.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Video not found: " + id));
        video.setLikes(video.getLikes() + 1);
        return video;
    }
}