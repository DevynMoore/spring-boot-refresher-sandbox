package xyz.oelderoth.springboot.demo.domain;

import jakarta.annotation.Nullable;
import java.time.Instant;

public record ItemPriceDto(
	int id,
	@Nullable Integer high,
	@Nullable Instant highTime,
	@Nullable Integer low,
	@Nullable Instant lowTime
) {}
