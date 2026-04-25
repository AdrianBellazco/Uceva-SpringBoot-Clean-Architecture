package uceva.cleanarchitecture.domain.repository;

import uceva.cleanarchitecture.domain.entity.Movie;
import java.util.List;

public abstract class MovieRepository {
    public abstract List<Movie> getAll(int countMovies);
}