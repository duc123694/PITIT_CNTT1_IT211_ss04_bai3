package com.btvn.bai3.controller;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private static final List<Movie> mockMovies = new ArrayList<>();

    static {
        mockMovies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        mockMovies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        mockMovies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
        mockMovies.add(new Movie("M004", "The Godfather", "Crime", 9.2));
    }

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() { return movieId; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public double getRating() { return rating; }
    }

    /**
     * TÌNH HUỐNG B: Lọc danh sách phim theo thể loại (Genre)
     * Endpoint chuẩn: GET /api/v1/movies?genre=Sci-Fi
     * Nếu không truyền tham số 'genre', API sẽ trả về toàn bộ danh sách phim.
     */
    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(value = "genre", required = false) String genre) {
        // Nếu không truyền thể loại, trả về tất cả phim
        if (genre == null || genre.trim().isEmpty()) {
            return mockMovies;
        }

        // Lọc danh sách phim có genre trùng với tham số truyền vào (không phân biệt hoa thường)
        return mockMovies.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    /**
     * TÌNH HUỐNG A: Xem thông tin chi tiết của một bộ phim theo ID cụ thể
     * Endpoint chuẩn: GET /api/v1/movies/M001
     */
    @GetMapping("/{movieId}")
    public Movie getMovieDetail(@PathVariable("movieId") String movieId) {
        // Tìm kiếm bộ phim theo ID, nếu không thấy trả về null (hoặc có thể throw Exception 404)
        return mockMovies.stream()
                .filter(movie -> movie.getMovieId().equalsIgnoreCase(movieId))
                .findFirst()
                .orElse(null);
    }
}
