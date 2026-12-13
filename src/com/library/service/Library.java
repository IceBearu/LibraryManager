package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public int getNextId(){
        return nextId;
    }

    public void add(LibraryItem item){
        items.add(item);
        nextId++;
    }

    public  void remove(LibraryItem item){
        items.remove(item);
    }

    public void update(LibraryItem item, String title, int year, String author, String genre){
        item.setTitle(title);
        item.setYear(year);
        if (item instanceof Book) {
            Book book = (Book) item;
            book.setAuthor(author);
            book.setGenre(genre);
        }
    }

    public ArrayList<LibraryItem> getAll(){
        return items;
    }

    public LibraryItem findById(int id){
        for (LibraryItem item : items){
            if (item.getId() == id){
                return item;
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> search(String keyword){
        ArrayList<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : items){
            boolean match = item.getTitle().contains(keyword);
            if (item instanceof Book){
                match = match || ((Book) item).getAuthor().contains(keyword);
            }
            if (match){
                results.add(item);
            }
        }
        return results;
    }
}