package org.csystem.regioninfo.io.file.util.delete;

import org.csystem.regioninfo.io.file.data.RegionInfoData;
import org.csystem.regioninfo.io.file.util.IRegionInfoConsumerExitPredicate;
import org.csystem.regioninfo.io.file.util.RegionInfoFileIOUtil;
import org.csystem.util.console.Console;

import java.io.IOException;
import java.io.RandomAccessFile;

import static org.csystem.regioninfo.io.file.data.DataStatus.ACTIVE;
import static org.csystem.regioninfo.io.file.data.DataStatus.DELETED;

public class DeleteRegionInfoConsumer implements IRegionInfoConsumerExitPredicate {
    private final long m_id;

    public DeleteRegionInfoConsumer(long id)
    {
        m_id = id;
    }

    public boolean acceptAndTest(RandomAccessFile raf) throws IOException
    {
        long curOffset = raf.getFilePointer();
        RegionInfoData regionInfoData = RegionInfoFileIOUtil.loadRegionInfo(raf);

        if (regionInfoData.getStatus() == ACTIVE && regionInfoData.getRegionInfo().getId() == m_id) {
            char option = Console.readChar("Are you sure you want to delete %s? If not input n or N:".formatted(regionInfoData.getRegionInfo()));

            if (option != 'n' && option != 'N') {
                raf.seek(curOffset);
                raf.writeByte((byte) DELETED.ordinal());
                Console.writeLine("Region info with id %d deleted", m_id);
            }

            return true;
        }

        return false;
    }
}
