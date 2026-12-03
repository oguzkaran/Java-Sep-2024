package org.csystem.regioninfo.io.file.helper;

import org.csystem.regioninfo.entity.RegionInfo;

import java.io.IOException;
import java.io.RandomAccessFile;

public class RegionInfoFileIOHelper {
    private RegionInfo m_regionInfo;

    public RegionInfoFileIOHelper()
    {
    }

    public RegionInfoFileIOHelper(RegionInfo regionInfo)
    {
        m_regionInfo = regionInfo;
    }

    public RegionInfo getRegionInfo()
    {
        return m_regionInfo;
    }

    public void setRegionInfo(RegionInfo regionInfo)
    {
        m_regionInfo = regionInfo;
    }

    public void saveRegionInfo(RandomAccessFile raf) throws IOException
    {
        raf.writeLong(m_regionInfo.getId());
        raf.writeUTF(m_regionInfo.getTitle());
        raf.writeUTF(m_regionInfo.getSummary());
        raf.writeDouble(m_regionInfo.getLatitude());
        raf.writeDouble(m_regionInfo.getLongitude());
        raf.writeUTF(m_regionInfo.getUrl());
        raf.writeUTF(m_regionInfo.getImageUrl());
    }

    public void loadRegionInfo(RandomAccessFile raf) throws IOException
    {
        long id = raf.readLong();
        String title = raf.readUTF();
        String summary = raf.readUTF();
        double latitude = raf.readDouble();
        double longitude = raf.readDouble();
        String url = raf.readUTF();
        String imageUrl = raf.readUTF();

        m_regionInfo = new RegionInfo(id, title, summary, latitude, longitude, url, imageUrl);
    }
}
