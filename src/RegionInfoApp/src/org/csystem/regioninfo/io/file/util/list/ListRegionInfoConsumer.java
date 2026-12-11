package org.csystem.regioninfo.io.file.util.list;

import org.csystem.regioninfo.io.file.data.RegionInfoData;
import org.csystem.regioninfo.io.file.util.IRegionInfoConsumer;
import org.csystem.regioninfo.io.file.util.RegionInfoFileIOUtil;
import org.csystem.util.console.Console;

import java.io.IOException;
import java.io.RandomAccessFile;

import static org.csystem.regioninfo.io.file.data.DataStatus.ACTIVE;

public class ListRegionInfoConsumer implements IRegionInfoConsumer {
    public void accept(RandomAccessFile raf) throws IOException
    {
        RegionInfoData regionInfoData = RegionInfoFileIOUtil.loadRegionInfo(raf);

        if (regionInfoData.getStatus() == ACTIVE)
            Console.writeLine("%s", regionInfoData.getRegionInfo());
    }
}
