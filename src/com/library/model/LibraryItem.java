package com.library.model;

import java.time.Year;

public abstract class LibraryItem implements Borrowable{
    private int id;
    private String title;
    private int year;
    private String borrower;

    public  LibraryItem(int id, String title, int year) {
        this.id = id;
        setTitle(title);
        setYear(year);
    }

    public  abstract String getDetails();

    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public  int getYear(){
        return  year;
    }

    public void setTitle(String title){
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void setYear(int year){
        if(year < 1450 || year > Year.now().getValue()){
            throw new IllegalArgumentException("Year must be from 1450 to the current year");
        }
        this.year = year;
    }


    @Override
    public  void  borrow(String name){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        borrower = name.trim();
    }

    @Override
    public void returnItem(){
        borrower = null;
    }

    @Override
    public boolean isBorrowed(){
        return  borrower != null;
    }

    public String getStatus(){
        if(isBorrowed()){
            return  "Borrowed by " + borrower;
        }
        return  "Available";
    }

    @Override
    public String toString(){
        return  title + " (" + year + ")";
    }


}