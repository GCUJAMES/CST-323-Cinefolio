package com.cinefolio.model;

import java.math.BigDecimal;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Movie title is required.")
    @Size(max = 150, message = "Title cannot exceed 150 characters.")
    @Column(nullable = false, length = 150)
    private String title;

    @NotBlank(message = "Genre is required.")
    @Size(max = 45, message = "Genre cannot exceed 45 characters.")
    @Column(nullable = false, length = 45)
    private String genre;

    @NotNull(message = "Release year is required.")
    @Min(value = 1888, message = "Release year must be 1888 or later.")
    @Max(value = 2100, message = "Release year cannot exceed 2100.")
    @Column(name = "release_year", nullable = false)
    private Integer releaseYear;

    @Size(max = 100, message = "Director cannot exceed 100 characters.")
    @Column(length = 100)
    private String director;

    @DecimalMin(value = "0.0", message = "Rating cannot be below 0.")
    @DecimalMax(value = "10.0", message = "Rating cannot exceed 10.")
    @Digits(integer = 2, fraction = 1,
            message = "Rating can have only one decimal place.")
    @Column(precision = 3, scale = 1)
    private BigDecimal rating;

    @NotBlank(message = "Watch status is required.")
    @Pattern(regexp = "Watched|Plan to Watch",
             message = "Select a valid watch status.")
    @Column(nullable = false, length = 45)
    private String status = "Plan to Watch";

    @Size(max = 1000, message = "Review cannot exceed 1000 characters.")
    @Column(length = 1000)
    private String review;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

}
