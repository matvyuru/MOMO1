package com.example.library.ejb;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class LibraryBean {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    private String generateIsbn() {
        StringBuilder sb = new StringBuilder("978");
        for (int i = 0; i < 9; i++) {
            sb.append((int)(Math.random() * 10));
        }
        String digits = sb.toString();
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = digits.charAt(i) - '0';
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        int check = (10 - (sum % 10)) % 10;
        return digits.substring(0, 3) + "-" +
                digits.substring(3, 4) + "-" +
                digits.substring(4, 8) + "-" +
                digits.substring(8, 12) + "-" + check;
    }

    public List<Author> getAllAuthors() {
        TypedQuery<Author> query = em.createQuery("SELECT a FROM Author a ORDER BY a.lastName", Author.class);
        return query.getResultList();
    }

    public Author findAuthor(Integer id) {
        return em.find(Author.class, id);
    }

    public void addAuthor(Author author) {
        em.persist(author);
    }

    public void updateAuthor(Author author) {
        em.merge(author);
    }

    public void deleteAuthor(Integer id) {
        Author author = em.find(Author.class, id);
        if (author != null) {
            em.remove(author);
        }
    }

    public List<Book> getAllBooks() {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b ORDER BY b.title", Book.class);
        return query.getResultList();
    }

    public Book findBook(Integer id) {
        return em.find(Book.class, id);
    }

    public void addBook(Book book) {
        if (book.getIsbn() == null || book.getIsbn().isBlank()) {
            book.setIsbn(generateIsbn());
        }
        em.persist(book);
    }

    public void updateBook(Book book) {
        em.merge(book);
    }

    public void deleteBook(Integer id) {
        Book book = em.find(Book.class, id);
        if (book != null) {
            em.remove(book);
        }
    }

    public List<Book> getBooksByAuthor(Integer authorId) {
        TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b WHERE b.author.id = :authorId ORDER BY b.title", Book.class);
        query.setParameter("authorId", authorId);
        return query.getResultList();
    }

}