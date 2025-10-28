package io.github.tiagoiwamoto.tiencurtador;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "tbl_link",
indexes = {
@Index(name = "ux_code", columnList = "code", unique = true),
@Index(name = "idx_expires_at", columnList = "expiresAt")
})
@Data
public class LinkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 2048)
    private String url;
    @Column(nullable = false, length = 32)
    private String code;
    private Instant createdAt;
    private Instant expiresAt;
}
