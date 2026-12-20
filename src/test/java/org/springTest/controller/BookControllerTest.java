package org.springTest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springTest.dto.BookDto;
import org.springTest.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookService bookService;

    @Test
    void createBook_shouldReturnCreated() throws Exception {
        BookDto request = new BookDto(null, "Clean Code", "Ivan");
        BookDto response = new BookDto(1L, "Clean Code", "Ivan");

        when(bookService.create(any(BookDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idBook").value(1L))
                .andExpect(jsonPath("$.nameBook").value("Clean Code"))
                .andExpect(jsonPath("$.readerName").value("Ivan"));
    }

    @Test
    void getAllBooks_shouldReturnList() throws Exception {
        List<BookDto> books = List.of(new BookDto(1L, "Clean Code", "Ivan"));

        when(bookService.getAll()).thenReturn(books);

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nameBook").value("Clean Code"));
    }

    @Test
    void updateBook_shouldReturnUpdated() throws Exception {
        BookDto request = new BookDto(null, "Effective Java", "Ivan");
        BookDto response = new BookDto(1L, "Effective Java", "Ivan");

        when(bookService.update(eq(1L), any(BookDto.class))).thenReturn(response);

        mockMvc.perform(put("/api/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nameBook").value("Effective Java"));
    }

    @Test
    void deleteBook_shouldReturnNoContent() throws Exception {
        doNothing().when(bookService).delete(1L);

        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent());
    }
}
