package com.alura.appmusica.repository;

import com.alura.appmusica.models.Artist;
import com.alura.appmusica.models.Music;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
    Optional<Artist> findByNameContainingIgnoreCase(String name);

    @Query("SELECT m FROM Artist a JOIN a.musics m")
    List<Music> listAllMusics();

    @Query("SELECT m FROM Artist a JOIN a.musics m WHERE a.name ILIKE %:artistName%")
    List<Music> listArtistMusic(String artistName);
}
