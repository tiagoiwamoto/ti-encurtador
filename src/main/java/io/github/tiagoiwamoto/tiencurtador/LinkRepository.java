package io.github.tiagoiwamoto.tiencurtador;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LinkRepository extends JpaRepository<LinkEntity, Long> {

    Optional<LinkEntity> findByCode(String code);
    Boolean existsByCode(String code);
}
