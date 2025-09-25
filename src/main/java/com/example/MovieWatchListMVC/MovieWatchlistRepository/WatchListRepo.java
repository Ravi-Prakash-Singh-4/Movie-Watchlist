package com.example.MovieWatchListMVC.MovieWatchlistRepository;

import com.example.MovieWatchListMVC.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WatchListRepo extends JpaRepository<Movie,Integer>{
}
