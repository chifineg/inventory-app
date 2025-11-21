package com.inventory.controller;

import com.inventory.model.Item;
import com.inventory.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@Controller
public class ViewController {

    private final ItemService itemService;

    public ViewController(ItemService itemService) {
        this.itemService = itemService;
    }

    // View all items
    @GetMapping("/items")
    public String viewItems(Model model) {
        model.addAttribute("items", itemService.getAllItems());
        return "items"; // HTML page: items.html
    }

    // Show form to add new item
    @GetMapping("/items/new")
    public String showAddForm(Model model) {
        model.addAttribute("item", new Item());
        return "add-item"; // HTML page: add-item.html
    }

    // Save new item
    @PostMapping("/items")
    public String addItem(@ModelAttribute("item") Item item) {
        itemService.saveItem(item);
        return "redirect:/items";
    }

    // Show form to edit existing item
    @GetMapping("/items/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Item item = itemService.getItemById(id);
        model.addAttribute("item", item);
        return "edit-item"; // HTML page: edit-item.html
    }

    // Update edited item
    @PostMapping("/items/update")
    public String updateItem(@ModelAttribute("item") Item item) {
        itemService.saveItem(item); // Same as add — Spring will update if ID exists
        return "redirect:/items";
    }

    // Delete item
    @GetMapping("/items/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return "redirect:/items";
    }
    @GetMapping("/items/search")
    public String searchItems(@RequestParam("keyword") String keyword, Model model) {
        List<Item> searchResults = itemService.searchByKeyword(keyword);
        model.addAttribute("items", searchResults);
        return "items"; // same template as the item list
    }

}
