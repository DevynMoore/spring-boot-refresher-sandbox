package xyz.oelderoth.springboot.demo.controllers;

import io.micrometer.core.annotation.Timed;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import xyz.oelderoth.springboot.demo.dto.ItemMappingDto;
import xyz.oelderoth.springboot.demo.service.ItemService;

@RestController
@RequestMapping("/item")
public class ItemController
{
	@Autowired
	private ItemService service;

	@GetMapping("/metadata")
	@Timed(value = "endpoint.response", extraTags = "item")
	public ResponseEntity<ItemMappingDto> metadata(@RequestParam(value = "id") int itemId) {
		var object = service.getItemMapping(itemId);

		return ResponseEntity.of(object);
	}
}
