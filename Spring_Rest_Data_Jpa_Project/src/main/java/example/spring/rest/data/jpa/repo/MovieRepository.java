package example.spring.rest.data.jpa.repo;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import example.spring.rest.data.jpa.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Collection<Movie> findByGenre(String genre);

    @Query("SELECT m FROM Movie m WHERE m.duration < :duration")
    Collection<Movie> findByDuration(@Param("duration") int duration);

}