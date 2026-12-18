package example.spring.rest.dao;

import java.util.Collection;

import org.springframework.stereotype.Repository;

import example.spring.rest.catalog.MovieCatalog;
import example.spring.rest.entity.Movie;

@Repository
public class MovieDao {
	public Collection<Movie> getAllMovies(){
		return MovieCatalog.getAllMovies();
		
	}
	

}
