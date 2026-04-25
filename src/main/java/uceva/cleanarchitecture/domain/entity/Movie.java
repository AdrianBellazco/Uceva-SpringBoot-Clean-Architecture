package uceva.cleanarchitecture.domain.entity;

public class Movie {
    public Integer id;
    public String title;
    public Integer year;
    public String genre;

    public Movie(Integer id, String title, Integer year, String genre) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.genre = genre;
    }
}