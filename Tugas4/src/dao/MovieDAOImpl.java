package dao;

import model.Movie;
import config.KoneksiDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAOImpl implements MovieDAO {

    @Override
    public void create(Movie movie) {
        String sql = "INSERT INTO movie (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, movie.getJudul());
            ps.setDouble(2, movie.getAlur());
            ps.setDouble(3, movie.getPenokohan());
            ps.setDouble(4, movie.getAkting());
            ps.setDouble(5, movie.getRating());
            
            ps.executeUpdate();
            System.out.println("Data berhasil ditambahkan!");
        } catch (SQLException e) {
            System.err.println("Gagal menambah data: " + e.getMessage());
        }
    }

    @Override
    public List<Movie> readAll() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM movie";
        
        try (Connection conn = KoneksiDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Movie m = new Movie();
                m.setId(rs.getInt("id"));
                m.setJudul(rs.getString("judul"));
                m.setAlur(rs.getDouble("alur"));
                m.setPenokohan(rs.getDouble("penokohan"));
                m.setAkting(rs.getDouble("akting"));
                m.setRating(rs.getDouble("nilai"));
                movies.add(m);
            }
        } catch (SQLException e) {
            System.err.println("Gagal membaca data: " + e.getMessage());
        }
        return movies;
    }

    @Override
    public Movie readById(int id) {
        String sql = "SELECT * FROM movie WHERE id = ?";
        Movie movie = null;
        
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setJudul(rs.getString("judul"));
                movie.setAlur(rs.getDouble("alur"));
                movie.setPenokohan(rs.getDouble("penokohan"));
                movie.setAkting(rs.getDouble("akting"));
                movie.setRating(rs.getDouble("nilai"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari data: " + e.getMessage());
        }
        return movie;
    }

    @Override
    public void update(Movie movie) {
        String sql = "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id=?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, movie.getJudul());
            ps.setDouble(2, movie.getAlur());
            ps.setDouble(3, movie.getPenokohan());
            ps.setDouble(4, movie.getAkting());
            ps.setDouble(5, movie.getRating());
            ps.setInt(6, movie.getId());
            
            ps.executeUpdate();
            System.out.println("Data berhasil diupdate!");
        } catch (SQLException e) {
            System.err.println("Gagal update data: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM movie WHERE id = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Data berhasil dihapus!");
        } catch (SQLException e) {
            System.err.println("Gagal menghapus data: " + e.getMessage());
        }
    }
}