package com.example.lostfound.service;

import com.example.lostfound.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    private List<Item> items = new ArrayList<>();

    public Item addItem(Item item){
        items.add(item);
        return item;
    }

    public List<Item> getAllItems(){
        return items;
    }

    public Item getItemById(int id){

        for(Item item : items){
            if(item.getITEM_ID() == id){
                return item;
            }
        }

        return null;
    }

    public Item updateStatus(int id, Item updatedItem){

        for(Item item : items){
            if(item.getITEM_ID() == id){
                item.setSTATUS(updatedItem.getSTATUS());
                return item;
            }
        }

        return null;
    }

    public String deleteItem(int id){

        items.removeIf(item -> item.getITEM_ID() == id);
        return "Item deleted successfully";
    }
}