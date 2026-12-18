package example.spring.rest.catalog;


import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import example.spring.rest.entity.Movie;

public class MovieCatalog {
	private static Map<Integer , Movie> allMovies;
	static {
		allMovies = new HashMap<>();
		Movie m1 = new Movie(101, "Neerja" , "Inspirational" , 135);
		Movie m2 = new Movie(102, "swadas" , "Inspirational" , 195);
		Movie m3 = new Movie(103, "dhurandar" , "action" , 135);
		Movie m4 = new Movie(104, "sachin -- A Billion Dreams" , "biography" , 125);
		
		allMovies.put(m1.getMovieId(), m1);
		allMovies.put(m2.getMovieId(), m2);
		allMovies.put(m3.getMovieId(), m3);
		allMovies.put(m4.getMovieId(), m4);
	}
	
	public static Collection<Movie> getAllMovies(){
		return allMovies.values();
	}

}
