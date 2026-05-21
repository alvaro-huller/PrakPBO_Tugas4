package controller;

import dao.MovieDAO;
import dao.MovieDAOImpl;
import model.Movie;
import java.util.List;

public class MovieController {
    private MovieDAO dao;

    public MovieController() {
        this.dao = new MovieDAOImpl();
    }
    
    public List<Movie> getAllMovies() {
        return dao.readAll();
    }
    
    public void tambahMovie(String judul, double alur, double penokohan, double akting) {
        // Validasi input
        if (alur < 0 || alur > 5 || penokohan < 0 || penokohan > 5 || akting < 0 || akting > 5) {
            System.out.println("Error: Nilai harus antara 0-5.");
            return;
        }
        Movie movie = new Movie(judul, alur, penokohan, akting);
        dao.create(movie);
    }

    public void updateMovie(int id, String judul, double alur, double penokohan, double akting) {
        if (alur < 0 || alur > 5 || penokohan < 0 || penokohan > 5 || akting < 0 || akting > 5) {
            System.out.println("Error: Nilai harus antara 0-5.");
            return;
        }
        Movie movie = new Movie(id, judul, alur, penokohan, akting, 0); // Nilai akan dihitung ulang di setter
        dao.update(movie);
    }

    public void hapusMovie(int id) {
        dao.delete(id);
    }
    
    public Movie cariMovie(int id) {
        return dao.readById(id);
    }
}