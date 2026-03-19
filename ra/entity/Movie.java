package ra.entity;

import java.util.Scanner;

public class Movie {
    private String movieId;
    private String movieName;
    private int duration;
    private int views;

    public Movie() {}

    public Movie(String movieId, String movieName, int duration, int views) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.duration = duration;
        this.views = views;
    }

    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public int getViews() { return views; }
    public void setViews(int views) { this.views = views; }

    public void inputData(Scanner sc) {
        System.out.print("Nhap ma phim: ");
        this.movieId = sc.nextLine();

        System.out.print("Nhap ten phim: ");
        this.movieName = sc.nextLine();

        do {
            System.out.print("Nhap thoi luong (>0): ");
            duration = Integer.parseInt(sc.nextLine());
        } while (duration <= 0);

        do {
            System.out.print("Nhap luot xem (>=0): ");
            views = Integer.parseInt(sc.nextLine());
        } while (views < 0);
    }

    public void displayData() {
        System.out.printf("%-10s | %-20s | %-5d | %-5d\n",
                movieId, movieName, duration, views);
    }
}