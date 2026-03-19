package ra.business;

import ra.entity.Movie;

import java.util.*;
import java.util.stream.Collectors;

public class MovieBusiness {
    private static MovieBusiness instance;
    private List<Movie> listMovie;

    private MovieBusiness() {
        listMovie = new ArrayList<>();
    }

    public static MovieBusiness getInstance() {
        if (instance == null) {
            instance = new MovieBusiness();
        }
        return instance;
    }

    public void displayList() {
        if (listMovie.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }
        listMovie.forEach(Movie::displayData);
    }

    public void addMovie(Movie movie) {
        boolean exists = listMovie.stream()
                .anyMatch(m -> m.getMovieId().equals(movie.getMovieId()));
        if (exists) {
            System.out.println("Ma phim da ton tai");
        } else {
            listMovie.add(movie);
        }
    }

    public void updateMovie(String id, Scanner sc) {
        Optional<Movie> opt = listMovie.stream()
                .filter(m -> m.getMovieId().equals(id))
                .findFirst();

        if (opt.isPresent()) {
            Movie m = opt.get();
            System.out.println("1. Ten | 2. Thoi luong | 3. Luot xem");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Ten moi: ");
                    m.setMovieName(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Thoi luong moi: ");
                    m.setDuration(Integer.parseInt(sc.nextLine()));
                    break;
                case 3:
                    System.out.print("Views moi: ");
                    m.setViews(Integer.parseInt(sc.nextLine()));
                    break;
            }
        } else {
            System.out.println("Không tìm thấy!");
        }
    }

    public void deleteMovie(String id) {
        boolean removed = listMovie.removeIf(m -> m.getMovieId().equals(id));
        if (!removed) {
            System.out.println("Khong ton tai");
        }
    }

    public void searchByName(String name) {
        List<Movie> result = listMovie.stream()
                .filter(m -> m.getMovieName().toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Khong tim thay!");
        } else {
            result.forEach(Movie::displayData);
        }
    }

    public void filterHot() {
        listMovie.stream()
                .filter(m -> m.getViews() >= 10000)
                .forEach(Movie::displayData);
    }

    public void sortByViewsDesc() {
        listMovie.stream()
                .sorted((a, b) -> b.getViews() - a.getViews())
                .forEach(Movie::displayData);
    }
}