package com.example.macquarie.library;

import java.time.LocalDate;

public record ResourceResponse(Long id, ResourceType resourceType, String name, LocalDate dateCreated, String location) {
}
