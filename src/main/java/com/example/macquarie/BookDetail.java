package com.example.macquarie;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

public record  BookDetail (Long id, String title, String author, Double price){


}
