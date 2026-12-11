package org.csystem.regioninfo.io.file.util.update;

import org.csystem.regioninfo.entity.RegionInfo;
import org.csystem.regioninfo.io.file.data.RegionInfoData;
import org.csystem.regioninfo.io.file.util.IRegionInfoConsumerExitPredicate;
import org.csystem.regioninfo.io.file.util.RegionInfoFileIOUtil;
import org.csystem.util.console.Console;

import java.io.IOException;
import java.io.RandomAccessFile;

import static org.csystem.regioninfo.io.file.data.DataStatus.ACTIVE;
import static org.csystem.regioninfo.io.file.data.DataStatus.UPDATED;

public class UpdateRegionInfoConsumer implements IRegionInfoConsumerExitPredicate {
    private final long m_id;

    public UpdateRegionInfoConsumer(long id)
    {
        m_id = id;
    }

    private void readRegionInfoByStdinForUpdate(RegionInfo regionInfo)
    {
        Console.writeLine("Current title:%s", regionInfo.getTitle());
        char option = Console.readChar("Do you want to update title? Input y or Y for yes:");

        if (option == 'y' || option == 'Y')
            regionInfo.setTitle(Console.readString("Input title:"));

        Console.writeLine("Current summary:%s", regionInfo.getSummary());
        option = Console.readChar("Do you want to update summary? Input y or Y for yes:");

        if (option == 'y' || option == 'Y')
            regionInfo.setSummary(Console.readString("Input summary:"));

        Console.writeLine("Current latitude:%f", regionInfo.getLatitude());
        option = Console.readChar("Do you want to update latitude? Input y or Y for yes:");

        if (option == 'y' || option == 'Y')
            regionInfo.setLatitude(Console.readDouble("Input latitude:"));

        Console.writeLine("Current longitude:%f", regionInfo.getLongitude());
        option = Console.readChar("Do you want to update longitude? Input y or Y for yes:");

        if (option == 'y' || option == 'Y')
            regionInfo.setLongitude(Console.readDouble("Input longitude:"));

        Console.writeLine("Current url:%s", regionInfo.getUrl());
        option = Console.readChar("Do you want to update url? Input y or Y for yes:");

        if (option == 'y' || option == 'Y')
            regionInfo.setUrl(Console.readString("Input url:"));

        Console.writeLine("Current image url:%s", regionInfo.getImageUrl());
        option = Console.readChar("Do you want to update image url? Input y or Y for yes:");

        if (option == 'y' || option == 'Y')
            regionInfo.setImageUrl(Console.readString("Input image url:"));
    }
    public boolean acceptAndTest(RandomAccessFile raf) throws IOException
    {
        long curOffset = raf.getFilePointer();
        RegionInfoData regionInfoData = RegionInfoFileIOUtil.loadRegionInfo(raf);

        if (regionInfoData.getStatus() == ACTIVE && regionInfoData.getRegionInfo().getId() == m_id) {
            raf.seek(curOffset);
            raf.writeByte((byte)UPDATED.ordinal());
            readRegionInfoByStdinForUpdate(regionInfoData.getRegionInfo());
            RegionInfoFileIOUtil.updateRegionInfo(raf, regionInfoData);

            return true;
        }

        return false;
    }
}
