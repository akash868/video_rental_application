package com.crio.securitydemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crio.securitydemo.dto.ApiResponse;
import com.crio.securitydemo.dto.VideoRequest;
import com.crio.securitydemo.entity.Video;
import com.crio.securitydemo.service.VideoService;

@RestController
@RequestMapping("api/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @GetMapping("/available")
    public ResponseEntity<ApiResponse> getAvailableVideos() {
        List<Video> videos = videoService.getAvailableVideos();
        return ResponseEntity.ok(new ApiResponse(true, "Available videos fetched successfully", videos));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse> searchVideosByTitle(@RequestParam String title) {
        List<Video> videos = videoService.searchVideosByTitle(title);
        return ResponseEntity.ok(new ApiResponse(true, "Videos fetched successfully", videos));
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> getAllVideos() {
        List<Video> videos = videoService.getAllVideos();
        return ResponseEntity.ok(new ApiResponse(true, "All videos fetched successfully", videos));
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> getVideoById(@PathVariable Long id){
        Video video = videoService.getVideoById(id);
        return ResponseEntity.ok(new ApiResponse(true, "Video fetched successfully", video));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> addVideo(@RequestBody VideoRequest video) {
        Video videoReq = new Video();
        videoReq.setTitle(video.getTitle());
        videoReq.setDirector(video.getDirector());
        videoReq.setGenre(video.getGenre());
        Video newVideo = videoService.addVideo(videoReq);
        return ResponseEntity.ok(new ApiResponse(true, "Video added successfully", newVideo));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> updateVideo(@PathVariable Long id, @RequestBody VideoRequest video) {
        Video videoReq = new Video();
        videoReq.setTitle(video.getTitle());
        videoReq.setDirector(video.getDirector());
        videoReq.setGenre(video.getGenre());
        Video updatedVideo = videoService.updateVideo(id, videoReq);
        return ResponseEntity.ok(new ApiResponse(true, "Video updated successfully", updatedVideo));
    }

    public ResponseEntity<ApiResponse> deleteVideo(Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.ok(new ApiResponse(true, "Video deleted successfully", null));
    }
}
