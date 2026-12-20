package org.springTest.service;

import org.springTest.dto.ReaderDto;
import org.springTest.entity.Book;
import org.springTest.entity.Reader;
import org.springTest.repository.ReaderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class ReaderService {

    private final ReaderRepository readerRepository;

    public ReaderService(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }

    public ReaderDto create(ReaderDto dto) {
        if (dto.name() == null || dto.name().isBlank() || dto.age() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Имя и возраст обязательны");
        }
        Reader reader = new Reader(dto.name(), dto.age());
        return toDto(readerRepository.save(reader));
    }

    @Transactional(readOnly = true)
    public ReaderDto getById(Long id) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Читатель с id " + id + " не найден"));
        return toDto(reader);
    }

    @Transactional(readOnly = true)
    public List<ReaderDto> getAll() {
        return readerRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public ReaderDto update(Long id, ReaderDto dto) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Читатель не найден"));
        if (dto.name() != null && !dto.name().isBlank()) {
            reader.setName(dto.name());
        }
        if (dto.age() != null) {
            reader.setAge(dto.age());
        }
        return toDto(readerRepository.save(reader));
    }

    public void delete(Long id) {
        if (!readerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Читатель не найден");
        }
        readerRepository.deleteById(id);
    }

    private ReaderDto toDto(Reader reader) {
        List<String> books = reader.getBooks().stream()
                .map(Book::getNameBook)
                .toList();
        return new ReaderDto(reader.getId(), reader.getName(), reader.getAge(), books);
    }
}
