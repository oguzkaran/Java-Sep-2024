package org.csystem.regioninfo.app;

import org.csystem.regioninfo.entity.RegionInfo;
import org.csystem.regioninfo.io.file.data.RegionInfoData;
import org.csystem.regioninfo.io.file.util.RegionInfoFileIOUtil;
import org.csystem.regioninfo.io.file.util.delete.DeleteRegionInfoConsumer;
import org.csystem.regioninfo.io.file.util.delete.DeleteRegionInfoEofRunnable;
import org.csystem.regioninfo.io.file.util.find.FindRegionInfoConsumer;
import org.csystem.regioninfo.io.file.util.list.ListRegionInfoConsumer;
import org.csystem.regioninfo.io.file.util.update.UpdateRegionInfoConsumer;
import org.csystem.regioninfo.io.file.util.update.UpdateRegionInfoEofRunnable;
import org.csystem.util.console.Console;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.csystem.regioninfo.io.file.data.DataStatus.ACTIVE;

class RegionInfoApp {
	private static final String DIR_PATH = "./data";
	private static final String PATH = DIR_PATH + "/regions.dat";
	private static final String MODE = "rwd";
	private static final int ID_BEGIN = 1;
	private RandomAccessFile m_raf;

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
				.append("- Find")
				.append('\n')
				.append("- List")
				.append('\n')
				.append("- Shrink")
				.append('\n')
				.append("- Update count")
				.append('\n')
				.append("- Quit")
				.append('\n')
				.append("Option:")
				.toString();
	}

	private RegionInfo readRegionInfoByStdin()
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
		RegionInfoFileIOUtil.insertRegionInfo(m_raf, readRegionInfoByStdin());
		Console.writeLine("-----------------------------------");
	}

	public void update() throws IOException
	{
		Console.writeLine("-----------------------------------");
		long id = Console.readLong("Input id to update:");

		RegionInfoFileIOUtil.walkRegionInfo(m_raf, new UpdateRegionInfoConsumer(id), new UpdateRegionInfoEofRunnable(id), 8);
		Console.writeLine("-----------------------------------");
	}

	public void delete() throws IOException
	{
		Console.writeLine("-----------------------------------");
		long id = Console.readLong("Input id to delete:");

		RegionInfoFileIOUtil.walkRegionInfo(m_raf, new DeleteRegionInfoConsumer(id), new DeleteRegionInfoEofRunnable(id), 8);

		Console.writeLine("-----------------------------------");
	}

	public void find() throws IOException
	{
		Console.writeLine("-----------------------------------");
		String text = Console.readString("Input title text contains:");

		Console.writeLine("Regions:");
		RegionInfoFileIOUtil.walkRegionInfo(m_raf, new FindRegionInfoConsumer(text), 8);
		Console.writeLine("-----------------------------------");
	}

	public void list() throws IOException
	{
		Console.writeLine("-----------------------------------");
		Console.writeLine("Regions:");
		RegionInfoFileIOUtil.walkRegionInfo(m_raf, new ListRegionInfoConsumer(), 8);
		Console.writeLine("-----------------------------------");
	}

	public void shrink() throws IOException
	{
		Console.writeLine("-----------------------------------");
		char option = Console.readChar("Are you sure you want to shrink? If not input n or N:");

		if (option == 'n' || option == 'N')
			return;

		String tempStr = "%s-temp".formatted(PATH);
		Path path = Path.of(PATH);
		Path temp = Path.of(tempStr);

		try (RandomAccessFile raf = new RandomAccessFile(tempStr, MODE)) {
			m_raf.seek(0);
			raf.writeLong(m_raf.readLong());
			while (true) {
				RegionInfoData regionInfoData = RegionInfoFileIOUtil.loadRegionInfo(m_raf);

				if (regionInfoData.getStatus() == ACTIVE)
					RegionInfoFileIOUtil.saveRegionInfoData(raf, regionInfoData);
			}
		}
		catch (EOFException ignore) {
			m_raf.close();
			Files.delete(path);
			Files.move(temp, path);
			m_raf = new RandomAccessFile(PATH, MODE);
			Console.writeLine("Data file shrunk successfully");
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
			case 'f', 'F' -> find();
			case 'l', 'L' -> list();
			case 's', 'S' -> shrink();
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