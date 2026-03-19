package ra.presentation;

import ra.business.MovieBusiness;
import ra.entity.Movie;

import java.util.Scanner;

public class MovieManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieBusiness business = MovieBusiness.getInstance();

        while (true) {
            System.out.println("\n MENU ");
            System.out.println("1. Hien thi");
            System.out.println("2. Them");
            System.out.println("3. Cap nhat");
            System.out.println("4. Xoa");
            System.out.println("5. Tim kiem");
            System.out.println("6. Loc phim hot");
            System.out.println("7. Sap xep viewr giam");
            System.out.println("8. Thoat");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    business.displayList();
                    break;
                case 2:
                    Movie m = new Movie();
                    m.inputData(sc);
                    business.addMovie(m);
                    break;
                case 3:
                    System.out.print("Nhap ID: ");
                    business.updateMovie(sc.nextLine(), sc);
                    break;
                case 4:
                    System.out.print("Nhap ID: ");
                    business.deleteMovie(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nhap ten: ");
                    business.searchByName(sc.nextLine());
                    break;
                case 6:
                    business.filterHot();
                    break;
                case 7:
                    business.sortByViewsDesc();
                    break;
                case 8:
                    return;
            }
        }
    }
}