package com.example.demo.contriller;

import java.time.Instant;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "short_urls")
@Setter
@Getter
public class ShortUrl {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "short_key", nullable = false, length = 10)
	private String shortKey;

	@Column(name = "original_url", nullable = false, length = Integer.MAX_VALUE)
	private String originalUrl;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "created_by")
	private User createdBy;

	@ColumnDefault("false")
	@Column(name = "is_private", nullable = false)
	private Boolean isPrivate = false;

	@Column(name = "expires_at")
	private Instant expiresAt;

	@ColumnDefault("0")
	@Column(name = "click_count", nullable = false)
	private Long clickCount;

	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "created_at", nullable = false)
	private Instant createdAt;

}
