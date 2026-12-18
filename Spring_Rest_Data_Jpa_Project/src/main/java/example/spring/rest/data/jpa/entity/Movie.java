
package example.spring.rest.data.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "Movie_Details")
public class Movie {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "movie_id")
    private Integer movieId;
@Column(name = "movie_title" , length = 40)
    private String title;
@Column(name = "movie_genre" , length = 20)
    private String genre;
@Column(name = "movie_duration")
    private int duration;

    // Default Constructor
    public Movie() {

    }

    // Parameterized Constructor
    public Movie(Integer movieId, String title, String genre, int duration) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    // Getter and Setter for movieId
    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    // Getter and Setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and Setter for genre
    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // Getter and Setter for duration
    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    
    @Override
    public String toString() {
        return "Movie [movieId=" + movieId
                + ", title=" + title
                + ", genre=" + genre
                + ", duration=" + duration + "]";
    }
}
