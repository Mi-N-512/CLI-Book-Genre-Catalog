/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.book;

import java.util.ArrayList;


/**
 *
 * @author Contributor
 */
public class Libary extends Book {

    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Book book1 = new Book("The Notebook","Nicholas Sparks",Genre.ROMANCE);
        Book book2 = new Book("Harry Potter and the Philosopher's Stone","J. K. Rowling",Genre.FANTASY);
        Book book3 = new Book("How to Be a Good Creature","Sy Montgomery",Genre.ROMANCE);
        
        ArrayList<Book> bookStore = new ArrayList();
        bookStore.add(book1);
        bookStore.add(book2);
        bookStore.add(book3);
        
        /*ArrayList<String> bookStore = new ArrayList();
        bookStore.add("The Notebook by Nicholas Sparks ,Romance novel");
        bookStore.add("Harry Potter and the Philosopher's Stone, J. K. Rowling ,Fantasy");
        bookStore.add("How to Be a Good Creature by Sy Montgomery , Science");*/
        
        for (int i = 0; i < 3; i++) {
            System.out.println(bookStore);
        }
        
    }

    public Libary(String title, String author, Genre genre) {
        super(title, author, genre);
    }
    
}
