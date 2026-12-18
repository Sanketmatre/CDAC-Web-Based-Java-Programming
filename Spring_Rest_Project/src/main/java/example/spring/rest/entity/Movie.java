package example.spring.rest.entity;

public class Movie {
private Integer movieId;
private String title;
private String gere;
private int duration;

	public Movie() {
		
	}

	public Movie(Integer movieId, String title, String gere, int duration) {
		super();
		this.movieId = movieId;
		this.title = title;
		this.gere = gere;
		this.duration = duration;
	}

	public Integer getMovieId() {
		return movieId;
	}

	public void setMovieId(Integer movieId) {
		this.movieId = movieId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGere() {
		return gere;
	}

	public void setGere(String gere) {
		this.gere = gere;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", title=" + title + ", gere=" + gere + ", duration=" + duration + "]";
	}
	

}
