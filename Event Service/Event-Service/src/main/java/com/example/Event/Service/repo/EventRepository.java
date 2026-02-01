package com.example.Event.Service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Event.Service.entity.EventEntity;

public interface EventRepository extends JpaRepository<EventEntity, Long> {

	List<EventEntity> findByEventNameIgnoreCaseContaining(String name);
}
