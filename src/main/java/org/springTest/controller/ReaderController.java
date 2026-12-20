package org.springTest.controller;

import org.springTest.dto.ReaderDto;
import org.springTest.service.ReaderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readers")
public class ReaderController {

    private final ReaderService readerService;

    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReaderDto create(@RequestBody ReaderDto dto) {
        return readerService.create(dto);
    }

    @GetMapping("/{id}")
    public ReaderDto getById(@PathVariable Long id) {
        return readerService.getById(id);
    }

    @GetMapping
    public List<ReaderDto> getAll() {
        return readerService.getAll();
    }

    @PutMapping("/{id}")
    public ReaderDto update(@PathVariable Long id, @RequestBody ReaderDto dto) {
        return readerService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        readerService.delete(id);
    }
}
