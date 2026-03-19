package xyz.oelderoth.springboot.demo.mappers;

import xyz.oelderoth.springboot.demo.clients.runelite.dto.RuneliteItemMappingDto;
import xyz.oelderoth.springboot.demo.domain.ItemMappingDto;

public class ItemMappingMapper
{
	private ItemMappingMapper() {}

	public static ItemMappingDto toDomain(RuneliteItemMappingDto clientDto) {
		return new ItemMappingDto(
			clientDto.id(),
			clientDto.name(),
			clientDto.examine(),
			clientDto.value(),
			clientDto.highalch(),
			clientDto.lowalch(),
			clientDto.buyLimit()
		);
	}
}
