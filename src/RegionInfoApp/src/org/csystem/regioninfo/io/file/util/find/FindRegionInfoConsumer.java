package org.csystem.regioninfo.io.file.util.find;

import org.csystem.regioninfo.io.file.data.RegionInfoData;
import org.csystem.regioninfo.io.file.util.IRegionInfoConsumer;
import org.csystem.regioninfo.io.file.util.RegionInfoFileIOUtil;
import org.csystem.util.console.Console;

import java.io.IOException;
import java.io.RandomAccessFile;

import static org.csystem.regioninfo.io.file.data.DataStatus.ACTIVE;

public class FindRegionInfoConsumer implements IRegionInfoConsumer {
    private final String m_text;

    public FindRegionInfoConsumer(String text)
    {
        m_text = text;
    }

    public void accept(RandomAccessFile raf) throws IOException
    {
        RegionInfoData regionInfoData = RegionInfoFileIOUtil.loadRegionInfo(raf);

        if (regionInfoData.getStatus() == ACTIVE && regionInfoData.getRegionInfo().getTitle().contains(m_text))
            Console.writeLine(regionInfoData.getRegionInfo());
    }
}
