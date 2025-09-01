package com.angelica.series_filmes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.angelica.series_filmes.entity.Serie;

@Repository
public interface SerieRepository extends JpaRepository<Serie, Long> {

}
