package com.example.lostfound.controller;

import com.example.lostfound.model.Item;
import com.example.lostfound.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService service;

    @PostMapping
    public Item addItem(@RequestBody Item item){
        return service.addItem(item);
    }

    @GetMapping
    public List<Item> getAllItems(){
        return service.getAllItems();
    }

    @GetMapping("/{id}")
    public Item getItemById(@PathVariable int id){
        return service.getItemById(id);
    }

    @PutMapping("/{id}")
    public Item updateStatus(@PathVariable int id, @RequestBody Item item){
        return service.updateStatus(id, item);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable int id){
        return service.deleteItem(id);
    }
}