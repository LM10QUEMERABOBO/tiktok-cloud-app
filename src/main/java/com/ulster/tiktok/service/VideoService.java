package com.ulster.tiktok.service;

import com.azure.cosmos.models.PartitionKey;
import com.ulster.tiktok.model.VideoMetadata;
import com.ulster.tiktok.repository.VideoRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@Profile("!local")
public class VideoService {

    private final VideoRepository videoRepository;
    private final BlobStorageService blobStorageService;

    public VideoService(VideoRepository videoRepository, BlobStorageService blobStorageService) {
        this.videoRepository = videoRepository;
        this.blobStorageService = blobStorageService;
    }

    @Cacheable("videoFeed")
    public List<VideoMetadata> getAllVideos() {
        List<VideoMetadata> videos = new ArrayList<>();
        videoRepository.findAll().forEach(videos::add);
        videos.sort(Comparator.comparing(VideoMetadata::getCreatedAt).reversed());
        return videos;
    }

    @CacheEvict(value = "videoFeed", allEntries = true)
    public VideoMetadata uploadNewVideo(String title, String creator, MultipartFile file) throws IOException {
        String videoUrl = blobStorageService.uploadVideo(file);
        VideoMetadata metadata = new VideoMetadata(title, creator, videoUrl);
        return videoRepository.save(metadata);
    }

    @CacheEvict(value = "videoFeed", allEntries = true)
    public VideoMetadata likeVideo(String id) {
        VideoMetadata video = videoRepository.findById(id, new PartitionKey("general"))
                .orElseThrow(() -> new RuntimeException("Video not found: " + id));
        video.setLikes(video.getLikes() + 1);
        return videoRepository.save(video);
    }
}
