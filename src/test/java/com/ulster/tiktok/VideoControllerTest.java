package com.ulster.tiktok;

import com.ulster.tiktok.controller.VideoController;
import com.ulster.tiktok.model.VideoMetadata;
import com.ulster.tiktok.service.VideoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VideoController.class)
class VideoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private VideoService videoService;

    @Test
    void shouldReturnVideoFeed() throws Exception {
        VideoMetadata sample = new VideoMetadata("Test Video", "@krish", "https://blob.core.windows.net/videos/test.mp4");
        when(videoService.getAllVideos()).thenReturn(List.of(sample));

        mockMvc.perform(get("/api/videos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Video"))
                .andExpect(jsonPath("$[0].creator").value("@krish"));
    }

    @Test
    void shouldUploadVideoSuccessfully() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "demo.mp4", "video/mp4", "dummy-bytes".getBytes());
        VideoMetadata saved = new VideoMetadata("Demo", "@krish", "https://blob.core.windows.net/videos/demo.mp4");

        when(videoService.uploadNewVideo(eq("Demo"), eq("@krish"), any())).thenReturn(saved);

        mockMvc.perform(multipart("/api/videos/upload")
                        .file(file)
                        .param("title", "Demo")
                        .param("creator", "@krish"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.videoUrl").value("https://blob.core.windows.net/videos/demo.mp4"));
    }
}
