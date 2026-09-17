/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.book;

/**
 *
 * @author Contributor
 */

enum Genre{
   FICTION, SCIENCE_FICTION, MYSTERY, FANTASY, ROMANCE;
} 
      

public class Book {

   
        String title;
        String author;
        Genre genre;

    public Book(String title, String author, Genre genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Book{" + "title=" + title + ", author=" + author + ", genre=" + genre + '}';
    }
        
            
        
        
    }

    

