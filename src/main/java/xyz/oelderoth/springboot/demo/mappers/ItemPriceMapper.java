package xyz.oelderoth.springboot.demo.mappers;

import xyz.oelderoth.springboot.demo.clients.runelite.dto.RuneliteLatestPriceDto;
import xyz.oelderoth.springboot.demo.domain.ItemPriceDto;

public class ItemPriceMapper
{
	private ItemPriceMapper() {}

	public static ItemPriceDto toDomain(int itemId, RuneliteLatestPriceDto clientDto) {
		return new ItemPriceDto(
			itemId,
			clientDto.high(),
			clientDto.highTime(),
			clientDto.low(),
			clientDto.lowTime()
		);
	}
}
