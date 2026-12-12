package com.library.model;

public class Book extends LibraryItem{
    private String author;
    private String genre;


    public Book(int id, String title, int year, String author, String genre){
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
    }

    public  String getAuthor(){
        return  author;
    }

    public String getGenre(){
        return  genre;
    }

    public  void setAuthor(String author){
        if(author == null || author.trim().isEmpty()){
            throw new IllegalArgumentException("Author cannot be empty");
        }
        this.author = author.trim();
    }

    public void setGenre(String genre){
        if(genre == null || genre.isEmpty()){
            throw new IllegalArgumentException("Please choose a genre.");
        }
        this.genre = genre;
    }

    @Override
    public String getDetails(){
        return "Book: " + getTitle() + "\nAuthor: " + author +"\nYear: " + getYear() + "\nGenre: " + genre + "\nStatus: " + getStatus();
    }
}