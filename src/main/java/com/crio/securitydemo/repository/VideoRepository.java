package com.crio.securitydemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.securitydemo.entity.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {
   
}
