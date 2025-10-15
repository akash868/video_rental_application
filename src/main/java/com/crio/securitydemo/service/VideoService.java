package com.crio.securitydemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crio.securitydemo.entity.Video;
import com.crio.securitydemo.repository.VideoRepository;

@Service
public class VideoService {
   @Autowired 
   private VideoRepository videoRepository;

   public List<Video> getAllVideos() {
      return videoRepository.findAll();
   }

    public Video addVideo(Video video) {
        return videoRepository.save(video);
    }

    public void deleteVideo(Long id) {
        videoRepository.deleteById(id);
    }

    public Video updateVideo(Long id, Video updatedVideo) {
        return videoRepository.findById(id).map(video -> {
            video.setTitle(updatedVideo.getTitle());
            video.setDirector(updatedVideo.getDirector());
            video.setGenre(updatedVideo.getGenre());
            video.setAvailabilityStatus(updatedVideo.getAvailabilityStatus());
            return videoRepository.save(video);
        }).orElseThrow(() -> new RuntimeException("Video not found with id: " + id));
    }

    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + id));
    }

    public List<Video> getAvailableVideos() {
        return videoRepository.findAll().stream()
                .filter(Video::getAvailabilityStatus)
                .toList();
    }

    public List<Video> searchVideosByTitle(String title) {
        return videoRepository.findAll().stream()
                .filter(video -> video.getTitle().equalsIgnoreCase(title))
                .toList();
    }
}
