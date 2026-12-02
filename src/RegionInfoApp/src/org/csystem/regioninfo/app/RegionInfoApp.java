package org.csystem.regioninfo.app;

import org.csystem.util.console.Console;

class RegionInfoApp {
	public static String menu()
	{
		return new StringBuilder()
				.append("1.Add")
				.append('\n')
				.append("2.Update")
				.append('\n')
				.append("3.Delete")
				.append('\n')
				.append("4.Search")
				.append('\n')
				.append("5.Exit")
				.append('\n')
				.append("Option:")
				.toString();
	}

	public static void add()
	{
		Console.writeLine("-----------------------------------");
		Console.writeLine("Add selected");
		Console.writeLine("-----------------------------------");
	}
	
	public static void update()
	{
		System.out.println("-----------------------------------");
		System.out.println("Update selected");
		System.out.println("-----------------------------------");
	}
	
	public static void delete()
	{
		System.out.println("-----------------------------------");
		System.out.println("Delete selected");
		System.out.println("-----------------------------------");
	}
	
	public static void search()
	{
		System.out.println("-----------------------------------");
		System.out.println("Search selected");
		System.out.println("-----------------------------------");
	}
	
	public static void exit()
	{
		System.out.println("-----------------------------------");
		System.out.println("Thanks");
		System.out.println("C and System Programmers Association");
		System.out.println("-----------------------------------");
		System.exit(0);
	}
	
	public static void invalidOption()
	{
		System.out.println("-----------------------------------");
		System.out.println("Invalid option");
		System.out.println("-----------------------------------");
	}
	
	public static void doByOption(char option)
	{
		switch (option) {
			case 'a', 'A' -> add();
			case 'u', 'U' -> update();
			case 'd', 'D' -> delete();
			case 's', 'S' -> search();
			case 'q', 'Q' -> exit();
			default -> invalidOption();
		}
	}
	
	public static void run()
	{
		String menuText = menu();

		while (true)
			doByOption(Console.readChar(menuText, "Option must be a single character!!!\n"));
	}
}