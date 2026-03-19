package xyz.oelderoth.springboot.demo.clients.runelite.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.annotation.Nullable;
import java.time.Instant;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RuneliteLatestPriceDto(
	@Nullable
	Integer high,
	@JsonFormat(shape = JsonFormat.Shape.NUMBER_INT)
	@Nullable
	Instant highTime,
	@Nullable
	Integer low,
	@JsonFormat(shape = JsonFormat.Shape.NUMBER_INT)
	@Nullable
	Instant lowTime
) { }
