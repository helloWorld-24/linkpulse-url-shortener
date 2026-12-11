package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.contriller.ShortUrl;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {
 
	@Query("select su from ShortUrl su where su.isPrivate = false order by su.createdAt desc")
	@EntityGraph(attributePaths = {"createdBy"})
	List<ShortUrl> findPublicShortUrls();
	 
	boolean existsByShortKey(String shortKey);

	Optional<ShortUrl> findByShortKey(String shortKey);
}
