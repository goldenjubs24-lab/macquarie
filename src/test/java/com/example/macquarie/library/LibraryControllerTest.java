package com.example.macquarie.library;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LibraryController.class)
class LibraryControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    LibraryService libraryService;

    @Test
    void createResource() throws Exception {
        String addResource = """
                {
                    "resourceType" : "BOOK",
                    "name"  : "Teach Your Self"
                }
                """;

        ResourceResponse resourceResponse = new ResourceResponse(1L,ResourceType.BOOK,"Teach Your Self", LocalDate.now(), "BOOK-1");
        when(libraryService.addBook(any())).thenReturn(resourceResponse);
        mockMvc.perform(post("/library/addResource").contentType("application/json").content(addResource))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));

    }

    @Test
    void getListByRange() throws Exception {
        List<ResourceResponse> resourceResponse = List.of(new ResourceResponse(1L,ResourceType.BOOK,"Teach Your Self", LocalDate.now(), "BOOK-1"),
                new ResourceResponse(2L,ResourceType.BOOK,"Teach Your Self", LocalDate.now(), "BOOK-2"));
        when(libraryService.getByRange(1L,2L)).thenReturn(resourceResponse);
        mockMvc.perform(get("/library/getListById").param("fromId","1").param("toId","2"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$.[0].id").value(1))
                .andExpect(jsonPath("$.[1].id").value(2));
    }
}