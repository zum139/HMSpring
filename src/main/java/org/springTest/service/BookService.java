package org.springTest.service;

import org.springTest.dto.BookDto;
import org.springTest.entity.Book;
import org.springTest.entity.Reader;
import org.springTest.repository.BookRepository;
import org.springTest.repository.ReaderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;

    public BookService(BookRepository bookRepository, ReaderRepository readerRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
    }

    public BookDto create(BookDto dto) {
        if (dto.nameBook() == null || dto.nameBook().isBlank() || dto.readerName() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Название книги и имя читателя обязательны");
        }
        Reader reader = readerRepository.findByName(dto.readerName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Читатель с именем " + dto.readerName() + " не найден"));
        Book book = new Book(dto.nameBook(), reader);
        return toDto(bookRepository.save(book));
    }

    @Transactional(readOnly = true)
    public BookDto getById(Long idBook) {
        Book book = bookRepository.findById(idBook)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга с id " + idBook + " не найдена"));
        return toDto(book);
    }

    @Transactional(readOnly = true)
    public List<BookDto> getAll() {
        return bookRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public BookDto update(Long idBook, BookDto dto) {
        Book book = bookRepository.findById(idBook)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена"));
        if (dto.nameBook() != null && !dto.nameBook().isBlank()) {
            book.setNameBook(dto.nameBook());
        }
        if (dto.readerName() != null && !dto.readerName().isBlank()) {
            Reader reader = readerRepository.findByName(dto.readerName())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Читатель не найден"));
            book.setReader(reader);
        }
        return toDto(bookRepository.save(book));
    }

    public void delete(Long idBook) {
        if (!bookRepository.existsById(idBook)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Книга не найдена");
        }
        bookRepository.deleteById(idBook);
    }

    private BookDto toDto(Book book) {
        return new BookDto(book.getIdBook(), book.getNameBook(), book.getReader().getName());
    }
}
