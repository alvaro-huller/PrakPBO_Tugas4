package dao;

import model.Movie;
import java.util.List;

public interface MovieDAO {
    void create(Movie movie);
    List<Movie> readAll();
    Movie readById(int id);
    void update(Movie movie);
    void delete(int id);
}