package com.example.macquarie.library;

import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Add book to library
// get book from library
// get range of book from library
@RestController
@RequestMapping("/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService){
        this.libraryService = libraryService;
    }

    @PostMapping("addResource")
    public ResponseEntity<ResourceResponse> createResource(@RequestBody ResourceDetail resourceDetail){
        return ResponseEntity.status(HttpStatus.CREATED).body(libraryService.addBook(resourceDetail));
    }

    @GetMapping("getListById")
    public List<ResourceResponse> getListByRange(@RequestParam @NotNull Long fromId, @RequestParam @NotNull Long toId){
        return libraryService.getByRange(fromId,toId);
    }
}
