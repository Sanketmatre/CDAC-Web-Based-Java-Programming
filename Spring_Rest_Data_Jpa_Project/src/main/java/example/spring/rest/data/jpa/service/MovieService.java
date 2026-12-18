
package example.spring.rest.data.jpa.service;

import java.util.Collection;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.rest.data.jpa.entity.Movie;
import example.spring.rest.data.jpa.repo.MovieRepository;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepo;

    public Collection<Movie> getAllMovies() {
        return movieRepo.findAll();
    }

    public Movie getMovieById(Integer movieId) {

//        Movie foundmovie = null;
//
//        Optional<Movie> opRef = movieRepo.findById(movieId);
//
//        if (opRef.isPresent()) {
//            foundmovie = opRef.get();
//        }
//
//        return foundmovie;
        
       return  movieRepo.findById(movieId).orElse(null);
    }
    
    public void createMovie(Movie newMovie) {
    	movieRepo.save(newMovie);
    }
    
    public void updatedMovie(Movie updatedMovie) {
    	movieRepo.save(updatedMovie);
    }
    
    public void deletedMovie(Integer movieId) {
    	movieRepo.deleteById(movieId);
    }
    
    public Collection<Movie> getMovieByGenre(String genre) {
    	return movieRepo.findByGenre(genre);
    }
    
    public Collection<Movie> getMovieByDuration(Integer duration) {
        return movieRepo.findByDuration(duration);
    }
}


