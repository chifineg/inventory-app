package com.inventory.service;

import com.inventory.model.Item;
import com.inventory.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);

    }
    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));
    }
    public List<Item> searchByKeyword(String keyword) {
        return itemRepository.findByNameContainingIgnoreCase(keyword);
    }


}
