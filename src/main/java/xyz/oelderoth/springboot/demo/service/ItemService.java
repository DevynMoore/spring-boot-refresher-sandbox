package xyz.oelderoth.springboot.demo.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import xyz.oelderoth.springboot.demo.clients.runelite.RuneliteClient;
import xyz.oelderoth.springboot.demo.domain.ItemMappingDto;
import xyz.oelderoth.springboot.demo.domain.ItemPriceDto;
import xyz.oelderoth.springboot.demo.mappers.ItemMappingMapper;
import xyz.oelderoth.springboot.demo.mappers.ItemPriceMapper;

@Service
public class ItemService
{
	@Autowired
	private RuneliteClient runeliteClient;

	public Optional<ItemMappingDto> getItemMapping(int itemId) {
		return runeliteClient.getItemMapping(itemId).map(ItemMappingMapper::toDomain);
	}

	public Optional<ItemPriceDto> getItemPrice(int itemId) {
		return runeliteClient.getLatestPrice(itemId).map(price -> ItemPriceMapper.toDomain(itemId, price));
	}
}
