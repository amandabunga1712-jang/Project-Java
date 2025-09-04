package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setUp() {
        bookManager = new BookManager();
    }



    @Test
    @DisplayName("Test menambahkan buku")
    void testAddBook() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang ada")
    void testRemoveExistingBook() {
        Book buku = new Book("Basis Data", "ErLangga", 2021);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Basis Data");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    //Lengkapi Unit Test dibawah untuk buku yang memang tidak terdapat pada List
    @Test
    @DisplayName("Test menghapus buku yang tidak ada")
    void testRemoveNonExisitingBook() {
        Book buku = new Book("Basis Data", "ErLangga", 2021);
        bookManager.addBook(buku);
        boolean removed = bookManager.removeBook("Kriptografi");
        assertFalse(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    //Lengkapi Unit Test dibawah untuk menacari buku berdasarkan penulis
    @Test
    @DisplayName("Test mencari buku berdasarkan author")
    void testFindBooksByAuthor() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);
        var result = bookManager.findBooksByAuthor("Andi");
        assertEquals(1, result.size());
    }

    //Lengkapi Unit Test dibawah untuk seluruh buku yang ada di dalam list
    @Test
    @DisplayName("Test mendapatkan semua buku")
    void testGetAllBooks() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        Book buku2 = new Book("Basis Data", "ErLangga", 2021);
        bookManager.addBook(buku1);
        bookManager.addBook(buku2);
        var allBooks = bookManager.getAllBooks();
        assertEquals(2, allBooks.size());
        assertTrue(allBooks.contains(buku1));
        assertTrue(allBooks.contains(buku2));
    }
}
