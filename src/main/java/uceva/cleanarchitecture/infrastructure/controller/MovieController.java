package uceva.cleanarchitecture.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uceva.cleanarchitecture.application.usecase.GetAllMoviesUseCase;
import uceva.cleanarchitecture.domain.entity.Movie;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final GetAllMoviesUseCase getAllMoviesUseCase;

    public MovieController(GetAllMoviesUseCase getAllMoviesUseCase) {
        this.getAllMoviesUseCase = getAllMoviesUseCase;
    }

    @GetMapping("/{countMovies}")
    public List<Movie> getAll(@PathVariable int countMovies) {
        return getAllMoviesUseCase.execute(countMovies);
    }
}