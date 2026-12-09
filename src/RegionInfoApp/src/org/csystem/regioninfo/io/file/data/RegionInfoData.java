package org.csystem.regioninfo.io.file.data;

import org.csystem.regioninfo.entity.RegionInfo;

public class RegionInfoData {
    private final DataStatus m_status;
    private final RegionInfo m_region;

    public RegionInfoData(DataStatus dataStatus, RegionInfo region)
    {
        m_status = dataStatus;
        m_region = region;
    }

    public DataStatus getStatus()
    {
        return m_status;
    }

    public RegionInfo getRegionInfo()
    {
        return m_region;
    }
}
