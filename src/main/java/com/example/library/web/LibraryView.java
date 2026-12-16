package com.example.library.web;

import com.example.library.ejb.LibraryBean;
import com.example.library.entity.Author;
import com.example.library.entity.Book;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class LibraryView implements Serializable {

    @EJB
    private LibraryBean libraryBean;

    private List<Author> authors;
    private List<Book> books;
    private Author newAuthor = new Author();
    private Book newBook = new Book();
    private Integer selectedAuthorId;
    private Book editingBook;
    private Author editingAuthor;

    @PostConstruct
    public void init() {
        loadAuthors();
        loadBooks();
    }

    public void loadAuthors() {
        authors = libraryBean.getAllAuthors();
    }

    public void loadBooks() {
        books = libraryBean.getAllBooks();
    }

    public void addAuthor() {
        libraryBean.addAuthor(newAuthor);
        newAuthor = new Author();
        loadAuthors();
    }

    public void deleteAuthor(Integer id) {
        libraryBean.deleteAuthor(id);
        loadAuthors();
        loadBooks();
    }

    public void addBook() {
        if (selectedAuthorId != null) {
            Author author = libraryBean.findAuthor(selectedAuthorId);
            newBook.setAuthor(author);
            libraryBean.addBook(newBook);
            newBook = new Book();
            loadBooks();
        }
    }

    public void deleteBook(Integer id) {
        libraryBean.deleteBook(id);
        loadBooks();
    }

    public void editBook(Book book) {
        this.editingBook = book;
    }

    public void saveBook() {
        libraryBean.updateBook(editingBook);
        editingBook = null;
        loadBooks();
    }

    public void cancelBookEdit() {
        editingBook = null;
    }

    public void editAuthor(Author author) {
        this.editingAuthor = author;
    }

    public void saveAuthor() {
        libraryBean.updateAuthor(editingAuthor);
        editingAuthor = null;
        loadAuthors();
    }

    public void cancelAuthorEdit() {
        editingAuthor = null;
    }

    // Геттеры/сеттеры
    public Book getEditingBook() { return editingBook; }
    public Author getEditingAuthor() { return editingAuthor; }

    // Геттеры и сеттеры
    public List<Author> getAuthors() { return authors; }
    public List<Book> getBooks() { return books; }
    public Author getNewAuthor() { return newAuthor; }
    public void setNewAuthor(Author newAuthor) { this.newAuthor = newAuthor; }
    public Book getNewBook() { return newBook; }
    public void setNewBook(Book newBook) { this.newBook = newBook; }
    public Integer getSelectedAuthorId() { return selectedAuthorId; }
    public void setSelectedAuthorId(Integer selectedAuthorId) { this.selectedAuthorId = selectedAuthorId; }
}