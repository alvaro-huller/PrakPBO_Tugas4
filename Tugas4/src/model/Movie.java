package model;

public class Movie {
    private int id;
    private String judul;
    private double alur;
    private double penokohan;
    private double akting;
    private double rating;

    public Movie() {
    }

    public Movie(String judul, double alur, double penokohan, double akting) {
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.rating = hitungRating(alur, penokohan, akting);
    }

    public Movie(int id, String judul, double alur, double penokohan, double akting, double rating) {
        this.id = id;
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.rating = rating;
    }

    // method hitung rating
    private double hitungRating(double alur, double penokohan, double akting) {
        return (alur + penokohan + akting) / 3.0;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public double getAlur() {
        return alur;
    }
    public void setAlur(double alur) {
        this.alur = alur;
        this.rating = hitungRating(this.alur, this.penokohan, this.akting);
    }

    public double getPenokohan() {
        return penokohan;
    }
    public void setPenokohan(double penokohan) {
        this.penokohan = penokohan;
        this.rating = hitungRating(this.alur, this.penokohan, this.akting);
    }

    public double getAkting() {
        return akting;
    }
    public void setAkting(double akting) {
        this.akting = akting;
        this.rating = hitungRating(this.alur, this.penokohan, this.akting);
    }

    public double getRating() {
        return rating;
    }
    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Judul: %-20s | Alur: %.1f | Penokohan: %.1f | Akting: %.1f | Rating: %.2f", 
                id, judul, alur, penokohan, akting, rating);
    }
}