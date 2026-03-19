package xyz.oelderoth.springboot.demo.controllers;

import io.micrometer.core.annotation.Timed;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import xyz.oelderoth.springboot.demo.domain.ItemMappingDto;
import xyz.oelderoth.springboot.demo.domain.ItemPriceDto;
import xyz.oelderoth.springboot.demo.service.ItemService;

@RestController
@RequestMapping("/item")
@Timed
public class ItemController
{
	@Autowired
	private ItemService service;

	@GetMapping("/mapping")
	public ResponseEntity<ItemMappingDto> getItemMapping(@RequestParam(value = "id") int itemId) {
		var object = service.getItemMapping(itemId);

		return ResponseEntity.of(object);
	}

	@GetMapping("/latest")
	public ResponseEntity<ItemPriceDto> getLatestPrice(@RequestParam(value = "id") int itemId) {
		var object = service.getItemPrice(itemId);

		return ResponseEntity.of(object);
	}
}
