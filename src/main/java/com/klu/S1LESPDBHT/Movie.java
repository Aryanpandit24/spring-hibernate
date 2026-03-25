package com.klu.S1LESPDBHT;

public class Movie {
	int id;
    String title;
    String Genre;
    Double rating;
    public Movie() {
      
    }
  public Movie(int id, String title, String genre, Double rating) {
    super();
    this.id = id;
    this.title = title;
    Genre = genre;
    this.rating = rating;
  }
  public int getId() {
    return id;
  }
  public void setId(int id) {
    this.id = id;
  }
  public String getTitle() {
    return title;
  }
  public void setTitle(String title) {
    this.title = title;
  }
  public String getGenre() {
    return Genre;
  }
  public void setGenre(String genre) {
    Genre = genre;
  }
  public Double getRating() {
    return rating;
  }
  public void setRating(Double rating) {
    this.rating = rating;
  }
}
