package org.csystem.regioninfo.app;

import org.csystem.regioninfo.entity.RegionInfo;
import org.csystem.regioninfo.io.file.helper.RegionInfoFileIOHelper;
import org.csystem.util.console.Console;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

class RegionInfoApp {
	private static final String DIR_PATH = "./data";
	private static final String PATH = DIR_PATH + "/regions.dat";
	private static final String MODE = "rwd";
	private static final int ID_BEGIN = 1;
	private final RandomAccessFile m_raf;

	{
		try {
			Files.createDirectories(Path.of(DIR_PATH));
			m_raf = new RandomAccessFile(PATH, MODE);
			if (m_raf.length() == 0)
				m_raf.writeLong(ID_BEGIN);
		}
		catch (IOException e) {
			throw new UncheckedIOException(e.getMessage(), e);
		}
	}

	private static String menu()
	{
		return new StringBuilder()
				.append("- Add")
				.append('\n')
				.append("- Update")
				.append('\n')
				.append("- Delete")
				.append('\n')
				.append("- Search")
				.append('\n')
				.append("- List")
				.append('\n')
				.append("- Quit")
				.append('\n')
				.append("Option:")
				.toString();
	}

	private RegionInfo createRegionInfo()
	{
		String title = Console.readString("Input title:");
		String summary = Console.readString("Input summary:");
		double latitude = Console.readDouble("Input latitude:");
		double longitude = Console.readDouble("Input longitude:");
		String url = Console.readString("Input url:");
		String imageUrl = Console.readString("Input image url:");

		return new RegionInfo(0, title, summary, latitude, longitude, url, imageUrl);
	}

	private void add() throws IOException
	{
		Console.writeLine("-----------------------------------");
		Console.writeLine("Input region information:");
		RegionInfo regionInfo = createRegionInfo();

		m_raf.seek(0);
		long id = m_raf.readLong();

		regionInfo.setId(id);
		m_raf.seek(0);
		m_raf.writeLong(id + 1);

		m_raf.seek(m_raf.length());
		RegionInfoFileIOHelper helper = new RegionInfoFileIOHelper(regionInfo);

		helper.saveRegionInfo(m_raf);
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

	public void list() throws IOException
	{
		Console.writeLine("-----------------------------------");

		try {
			RegionInfoFileIOHelper helper = new RegionInfoFileIOHelper();

			m_raf.seek(8);
			Console.writeLine("Regions:");
			while (true) {
				helper.loadRegionInfo(m_raf);
				Console.writeLine("%s", helper.getRegionInfo());
			}
		}
		catch (EOFException ignore) {

		}

		Console.writeLine("-----------------------------------");
	}

	public void quit() throws IOException
	{
		Console.writeLine("-----------------------------------");
		m_raf.close();
		Console.writeLine("Thanks");
		Console.writeLine("C and System Programmers Association");
		Console.writeLine("-----------------------------------");
		System.exit(0);
	}
	
	public static void invalidOption()
	{
		Console.writeLine("-----------------------------------");
		Console.writeLine("Invalid option");
		Console.writeLine("-----------------------------------");
	}

	public void doByOption(char option) throws IOException
	{
		switch (option) {
			case 'a', 'A' -> add();
			case 'u', 'U' -> update();
			case 'd', 'D' -> delete();
			case 's', 'S' -> search();
			case 'l', 'L' -> list();
			case 'q', 'Q' -> quit();
			default -> invalidOption();
		}
	}
	
	public void run()
	{
		try {
			String menuText = menu();

			while (true)
				doByOption(Console.readChar(menuText, "Option must be a single character!!!\n"));
		}
		catch (Exception e) {
			Console.writeErrLine("Exception occurred:%s", e.getMessage());
		}
	}
}