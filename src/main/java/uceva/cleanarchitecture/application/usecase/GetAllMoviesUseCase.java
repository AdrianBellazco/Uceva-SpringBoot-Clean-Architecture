package uceva.cleanarchitecture.application.usecase;

import uceva.cleanarchitecture.domain.entity.Movie;
import uceva.cleanarchitecture.domain.repository.MovieRepository;
import java.util.List;

public class GetAllMoviesUseCase {
    private final MovieRepository movieRepository;

    public GetAllMoviesUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> execute(int countMovies) {
        return movieRepository.getAll(countMovies);
    }
}