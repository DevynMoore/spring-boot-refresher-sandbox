package xyz.oelderoth.springboot.demo.dto;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ItemMapping
{
	public int id;
	public String name;
	public String examine;
	public int value;
	public int lowAlchemy;
	public int highAlchemy;
	public int buyLimit;
}
