package com.mahmud.redissmarturlshortener.repository;

import com.mahmud.redissmarturlshortener.entity.UrlMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UrlMappingRepository extends JpaRepository<UrlMappingEntity, UUID> {
     Optional<UrlMappingEntity> findByShortCode(String shortCode);
 }
