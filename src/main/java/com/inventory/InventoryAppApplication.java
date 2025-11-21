package com.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.inventory.model.Item;
import com.inventory.service.ItemService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryAppApplication.class, args);
	}
	//@Bean
	//public CommandLineRunner testDatabase(ItemService itemService) {
	//	return args -> {
	//		// Save an item
	//		Item item = new Item("Laptop", "Electronics", 10, 899.99);
	//		itemService.saveItem(item);
//
	//		// Fetch and print all items
	//		itemService.getAllItems().forEach(i ->
	//				System.out.println(i.getId() + " - " + i.getName() + " (" + i.getQuantity() + ")")
	//		);
	//	};
	//}
}
