package xyz.oelderoth.springboot.demo.dto;

public record ItemMapping(
	int id,
	String name,
	String examine,
	int value,
	int lowAlchemy,
	int highAlchemy,
	int buyLimit
) {}
