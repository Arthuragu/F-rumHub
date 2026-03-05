package com.example.backend_forum.topics.repository;

import com.example.backend_forum.topics.entity.TopicModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TopicRepository extends JpaRepository<TopicModel, UUID> {

    Optional<TopicModel> findByIdAndActiveTrue(UUID id);

    Page<TopicModel> findAllByForumIdAndActiveTrue(UUID forumId, Pageable pageable);
}
