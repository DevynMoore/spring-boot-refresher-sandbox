package xyz.oelderoth.springboot.demo.clients.runelite;

import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.client.RestClient;
import xyz.oelderoth.springboot.demo.clients.runelite.dto.ItemMappingResponse;

@Slf4j
public class RuneliteClient
{
	private final String MAPPING_ENDPOINT = "/api/v1/osrs/mapping";

	@Autowired
	@Qualifier("runeliteClient")
	private RestClient client;

	public Optional<ItemMappingResponse> GetItem(int itemId) {
		log.debug("Retrieving item mapping for item: {}", itemId);

		return Optional.empty();
	}
}
