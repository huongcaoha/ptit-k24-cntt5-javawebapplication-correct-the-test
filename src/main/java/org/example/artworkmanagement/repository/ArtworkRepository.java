package org.example.artworkmanagement.repository;

import org.example.artworkmanagement.model.entity.Artwork;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {

    @Query("from Artwork a where (:search is null or a.title like concat('%',:search,'%') or a.artist like concat('%',:search,'%') )")
    Page<Artwork> findAllAndSearch(Pageable pageable, @Param("search") String search);
}
