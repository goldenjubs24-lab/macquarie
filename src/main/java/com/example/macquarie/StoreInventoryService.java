package com.example.macquarie;

import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StoreInventoryService {

    private final List<BookDetail> bookDetailList = List.of(new BookDetail(1L,"Title1","Author1",20.0),new BookDetail(2L,"title2","Author2",30.0));

    public List<BookDetail> getBooksByPrice(double fromPrice, double toPrice){

        return  bookDetailList.stream().filter( b -> b.price() >= fromPrice & b.price() <= toPrice).collect(Collectors.toUnmodifiableList());
    }

}
