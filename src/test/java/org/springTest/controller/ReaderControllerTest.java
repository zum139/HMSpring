package org.springTest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springTest.dto.ReaderDto;
import org.springTest.service.ReaderService;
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

@WebMvcTest(ReaderController.class)
class ReaderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ReaderService readerService;

    @Test
    void createReader_shouldReturnCreated() throws Exception {
        ReaderDto request = new ReaderDto(null, "Ivan", 25, null);
        ReaderDto response = new ReaderDto(1L, "Ivan", 25, List.of());

        when(readerService.create(any(ReaderDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/readers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Ivan"))
                .andExpect(jsonPath("$.age").value(25));
    }

    @Test
    void getReaderById_shouldReturnReader() throws Exception {
        ReaderDto response = new ReaderDto(1L, "Ivan", 25, List.of("Effective Java"));

        when(readerService.getById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/readers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ivan"))
                .andExpect(jsonPath("$.bookNames[0]").value("Effective Java"));
    }

    @Test
    void updateReader_shouldReturnUpdated() throws Exception {
        ReaderDto request = new ReaderDto(null, "IvanUpdated", 26, null);
        ReaderDto response = new ReaderDto(1L, "IvanUpdated", 26, List.of());

        when(readerService.update(eq(1L), any(ReaderDto.class))).thenReturn(response);

        mockMvc.perform(put("/api/readers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("IvanUpdated"))
                .andExpect(jsonPath("$.age").value(26));
    }

    @Test
    void deleteReader_shouldReturnNoContent() throws Exception {
        doNothing().when(readerService).delete(1L);

        mockMvc.perform(delete("/api/readers/1"))
                .andExpect(status().isNoContent());
    }
}
