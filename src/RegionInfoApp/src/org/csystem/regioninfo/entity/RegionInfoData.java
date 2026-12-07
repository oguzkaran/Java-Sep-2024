package org.csystem.regioninfo.entity;

public class RegionInfoData {
    private final boolean m_active;
    private final RegionInfo m_region;

    public RegionInfoData(boolean active, RegionInfo region)
    {
        m_active = active;
        m_region = region;
    }

    public boolean isActive()
    {
        return m_active;
    }

    public RegionInfo getRegionInfo()
    {
        return m_region;
    }
}
