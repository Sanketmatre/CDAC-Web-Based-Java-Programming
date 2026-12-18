package example.spring.rest.data.jpa.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import example.spring.rest.data.jpa.entity.Movie;
import example.spring.rest.data.jpa.exception.MovieNotFoundException;
import example.spring.rest.data.jpa.service.MovieService;

@RestController
@RequestMapping("/movies")
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@GetMapping
	public Collection<Movie> getAllMovies(){
		return movieService.getAllMovies();
	}
	
	@GetMapping("/with-genre/{genre}")
	 public Collection<Movie> getMovieByGenre(@PathVariable String genre) {
	    	return movieService.getMovieByGenre(genre);
	    }
	

@GetMapping("/duration/{duration}")
public Collection<Movie> getMovieByDuration(@PathVariable int duration) {
    return movieService.getMovieByDuration(duration);
}
	
//	@GetMapping("/{ID}")
//	public Movie getMovieById(@PathVariable("ID") Integer movieId) {
//		return movieService.getMovieById(movieId);
//	}
	
//	@GetMapping("/{ID}")
//	public Movie getMovieById(@PathVariable("ID") Integer movieId) {
//		Movie foundmovie =  movieService.getMovieById(movieId);
//		System.out.println(foundmovie);
//		if(foundmovie == null) 
//			throw new MovieNotFoundException("unable to find movie ID : " + movieId);
//		return foundmovie;
//	}
	
	@GetMapping("/{ID}")
	public ResponseEntity<Movie> getMovieById(@PathVariable("ID") Integer movieId) {
		Movie foundmovie =  movieService.getMovieById(movieId);
		ResponseEntity<Movie> responseEntity = ResponseEntity.notFound().build();
		if(foundmovie != null)
			responseEntity = responseEntity.ok(foundmovie);
		return responseEntity;
	}
	

	@PostMapping
	public void createMovie(@RequestBody Movie newMovie) {
		System.out.println("Movie recieved for creation: " + newMovie);
		movieService.createMovie(newMovie);
	}
	
	@PutMapping
	public void updatedMovie(@RequestBody Movie updatedMovie) {
		System.out.println("Movie recieved for creation: " + updatedMovie);
		movieService.updatedMovie(updatedMovie);
	}
	
	@DeleteMapping("/{movieId}")
	public void deletedMovie(@PathVariable Integer movieId) {
		
		movieService.deletedMovie(movieId);
	}
}
