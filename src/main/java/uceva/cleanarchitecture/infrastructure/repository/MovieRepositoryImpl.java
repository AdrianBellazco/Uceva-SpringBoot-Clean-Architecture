package uceva.cleanarchitecture.infrastructure.repository;

import uceva.cleanarchitecture.domain.entity.Movie;
import uceva.cleanarchitecture.domain.repository.MovieRepository;
import uceva.cleanarchitecture.infrastructure.datasource.MovieDatasource;
import java.util.List;

public class MovieRepositoryImpl extends MovieRepository {
    private final MovieDatasource movieDatasource;

    public MovieRepositoryImpl(MovieDatasource movieDatasource) {
        this.movieDatasource = movieDatasource;
    }

    @Override
    public List<Movie> getAll(int countMovies) {
        return movieDatasource.getAll(countMovies);
    }
}