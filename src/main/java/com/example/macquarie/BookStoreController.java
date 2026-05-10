package com.example.macquarie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/api/bookstore")
public class BookStoreController {

    @Autowired
    private StoreInventoryService storeInventoryService;

    @RequestMapping(value = "getByPrice/{p1}", method = RequestMethod.GET)
    public List<BookDetail> getBookByPrice(@RequestParam double p1, @RequestParam double toPrice){
        return storeInventoryService.getBooksByPrice(p1,toPrice);
    }
}
