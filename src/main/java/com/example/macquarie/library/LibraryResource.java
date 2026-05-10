package com.example.macquarie.library;

import java.time.LocalDate;

public record LibraryResource(Long id, ResourceType resourceType, String name, LocalDate date,String location) {
}
