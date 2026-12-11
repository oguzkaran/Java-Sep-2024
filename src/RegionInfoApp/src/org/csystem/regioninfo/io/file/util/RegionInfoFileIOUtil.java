package org.csystem.regioninfo.io.file.util;

import org.csystem.regioninfo.entity.RegionInfo;
import org.csystem.regioninfo.io.file.data.DataStatus;
import org.csystem.regioninfo.io.file.data.RegionInfoData;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

import static org.csystem.regioninfo.io.file.data.DataStatus.ACTIVE;
import static org.csystem.regioninfo.io.file.data.DataStatus.values;

public class RegionInfoFileIOUtil {
    private static final DataStatus [] DATA_STATUS = values();
    private RegionInfoFileIOUtil()
    {
        throw new UnsupportedOperationException("Utility class");
    }

    private static void saveRegionInfo(RandomAccessFile raf, RegionInfo regionInfo) throws IOException
    {
        raf.writeLong(regionInfo.getId());
        raf.writeUTF(regionInfo.getTitle());
        raf.writeUTF(regionInfo.getSummary());
        raf.writeDouble(regionInfo.getLatitude());
        raf.writeDouble(regionInfo.getLongitude());
        raf.writeUTF(regionInfo.getUrl());
        raf.writeUTF(regionInfo.getImageUrl());
    }

    public static void saveRegionInfoData(RandomAccessFile raf, RegionInfoData regionInfoData) throws IOException
    {
        saveRegionInfo(raf, regionInfoData.getRegionInfo());
    }

    public static void insertRegionInfo(RandomAccessFile raf, RegionInfo regionInfo) throws IOException
    {
        raf.seek(0);
        long id = raf.readLong();

        regionInfo.setId(id);
        raf.seek(0);
        raf.writeLong(id + 1);
        raf.seek(raf.length());
        raf.writeByte((byte)ACTIVE.ordinal());
        saveRegionInfo(raf, regionInfo);
    }

    public static void updateRegionInfo(RandomAccessFile raf, RegionInfoData regionInfoData) throws IOException
    {
        raf.seek(raf.length());
        raf.writeByte((byte)regionInfoData.getStatus().ordinal());
        saveRegionInfoData(raf, regionInfoData);
    }

    public static RegionInfoData loadRegionInfo(RandomAccessFile raf) throws IOException
    {
        DataStatus dataStatus = DATA_STATUS[raf.readByte()];
        long id = raf.readLong();
        String title = raf.readUTF();
        String summary = raf.readUTF();
        double latitude = raf.readDouble();
        double longitude = raf.readDouble();
        String url = raf.readUTF();
        String imageUrl = raf.readUTF();

        return new RegionInfoData(dataStatus, new RegionInfo(id, title, summary, latitude, longitude, url, imageUrl));
    }
    public static void walkRegionInfo(RandomAccessFile raf, IRegionInfoConsumer consumer, long startOffset) throws IOException
    {
        walkRegionInfo(raf, consumer, null, startOffset);
    }

    public static void walkRegionInfo(RandomAccessFile raf, IRegionInfoConsumer consumer, Runnable eofRunnable,
                                      long startOffset) throws IOException
    {
        try {
            raf.seek(startOffset);
            while (true)
                consumer.accept(raf);
        }
        catch (EOFException ignore) {
            if (eofRunnable != null)
                eofRunnable.run();
        }
    }

    public static void walkRegionInfo(RandomAccessFile raf, IRegionInfoConsumerExitPredicate consumer,
                                      Runnable eofRunnable, long startOffset) throws IOException
    {
        try {
            raf.seek(startOffset);
            while (true)
                if (consumer.acceptAndTest(raf))
                    break;
        }
        catch (EOFException ignore) {
            if (eofRunnable != null)
                eofRunnable.run();
        }
    }


}
