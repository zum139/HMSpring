package org.springTest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_book")
    private Long idBook;

    @Column(name = "name_book", nullable = false)
    private String nameBook;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reader_name", referencedColumnName = "name", nullable = false)
    private Reader reader;

    public Book() {
    }

    public Book(String nameBook, Reader reader) {
        this.nameBook = nameBook;
        this.reader = reader;
    }

    public Long getIdBook() { return idBook; }
    public void setIdBook(Long idBook) { this.idBook = idBook; }

    public String getNameBook() { return nameBook; }
    public void setNameBook(String nameBook) { this.nameBook = nameBook; }

    public Reader getReader() { return reader; }
    public void setReader(Reader reader) { this.reader = reader; }
}
