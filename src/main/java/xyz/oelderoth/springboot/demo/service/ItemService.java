package xyz.oelderoth.springboot.demo.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import xyz.oelderoth.springboot.demo.clients.runelite.RuneliteClient;
import xyz.oelderoth.springboot.demo.dto.ItemMappingDto;
import xyz.oelderoth.springboot.demo.mappers.ItemMappingMapper;

@Service
public class ItemService
{
	@Autowired
	private RuneliteClient runeliteClient;

	public Optional<ItemMappingDto> getItemMapping(int itemId) {
		return runeliteClient.getItemMapping(itemId).map(ItemMappingMapper::toDomainDto);
	}
}
