package com.example.MovieWatchListMVC.Service;

import com.example.MovieWatchListMVC.Model.Movie;
import com.example.MovieWatchListMVC.MovieWatchlistRepository.WatchListRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DatabaseService {
    @Autowired
    WatchListRepo watchListRepo;
    @Autowired
    RatingService ratingService;
    public void create(Movie movie){
        String rating = ratingService.getMovieRating(movie.getName());

        if(rating!=null){
         movie.setRating(Float.parseFloat(rating));
        }
        watchListRepo.save(movie);
    }

    public List<Movie> getAllMovie(){
      return watchListRepo.findAll();
    }

    public Movie getMovieById(Integer id ){
        return watchListRepo.findById(id).get();
    }

    public void update(Movie movie , Integer id) {
        // TODO Auto-generated method stub
        Movie toBeUpdated = getMovieById(id);
        toBeUpdated.setName(movie.getName());
        toBeUpdated.setRating(movie.getRating());
        toBeUpdated.setComment(movie.getComment());
        toBeUpdated.setPriority(movie.getPriority());
        toBeUpdated.setType(movie.getType());

        // Error not update take value from api but on create works
        String rating = ratingService.getMovieRating(toBeUpdated.getName());

        if(rating!=null){
            toBeUpdated.setRating(Float.parseFloat(rating));
        }

        watchListRepo.save(toBeUpdated);
    }

    public void deleteById( Integer id){
        watchListRepo.deleteById(id);
    }
}
