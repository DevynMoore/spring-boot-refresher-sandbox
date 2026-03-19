package xyz.oelderoth.springboot.demo.domain;

import jakarta.annotation.Nullable;

public record ItemMappingDto(
	int id,
	String name,
	String examine,
	@Nullable Integer value,
	@Nullable Integer lowAlchemy,
	@Nullable Integer highAlchemy,
	@Nullable Integer buyLimit
) {}
