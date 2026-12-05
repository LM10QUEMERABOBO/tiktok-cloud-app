package com.ulster.tiktok.repository;

import com.azure.spring.data.cosmos.repository.CosmosRepository;
import com.ulster.tiktok.model.VideoMetadata;
import org.springframework.stereotype.Repository;

@Repository
public interface VideoRepository extends CosmosRepository<VideoMetadata, String> {
}
